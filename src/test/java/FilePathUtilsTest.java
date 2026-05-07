package com.auction;

import com.auction.FilePathUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.nio.file.FileSystems;

import static org.junit.jupiter.api.Assertions.*;

class FilePathUtilsTest {

    // Lấy dấu phân cách của OS đang chạy (/ hoặc \)
    private static final String SEP = FileSystems.getDefault()
            .getSeparator();

    @Test
    @DisplayName("joinPath: nối 2 thành phần")
    void testJoinPath_twoComponents() {
        String result = FilePathUtils.joinPath("reports", "data.csv");

        // Dùng SEP thay vì hard-code "/" hay "\"
        assertEquals("reports" + SEP + "data.csv", result);
    }

    @Test
    @DisplayName("joinPath: nối 3 thành phần")
    void testJoinPath_threeComponents() {
        String result = FilePathUtils.joinPath("reports", "2024", "data.csv");

        assertEquals("reports" + SEP + "2024" + SEP + "data.csv", result);
    }

    @Test
    @DisplayName("joinPath: chỉ có 1 thành phần (không có more)")
    void testJoinPath_singleComponent() {
        String result = FilePathUtils.joinPath("data.csv");
        assertEquals("data.csv", result);
    }

    @Test
    @DisplayName("getFileName: đường dẫn Linux")
    void testGetFileName_linuxPath() {
        // Paths.get() hiểu "/" trên mọi OS → test này chạy OK ở mọi nơi
        String result = FilePathUtils.getFileName("/home/user/documents/report.pdf");
        assertEquals("report.pdf", result);
    }

    @Test
    @DisplayName("getFileName: đường dẫn Windows")
    void testGetFileName_windowsPath() {

        String path = FilePathUtils.joinPath("C:", "Users", "admin", "file.txt");
        String result = FilePathUtils.getFileName(path);
        assertEquals("file.txt", result);
    }

    @Test
    @DisplayName("getFileName: đường dẫn chỉ có tên file")
    void testGetFileName_noDirectory() {
        String result = FilePathUtils.getFileName("readme.md");
        assertEquals("readme.md", result);
    }

    @Test
    @DisplayName("getParentDir: lấy thư mục cha cross-platform")
    void testGetParentDir() {
        // Build path đúng chuẩn OS bằng joinPath
        String fullPath = FilePathUtils.joinPath("home", "user", "docs", "file.txt");
        String result = FilePathUtils.getParentDir(fullPath);

        String expected = FilePathUtils.joinPath("home", "user", "docs");
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("getParentDir: không có thư mục cha → trả về chuỗi rỗng")
    void testGetParentDir_noParent() {
        String result = FilePathUtils.getParentDir("file.txt");
        assertEquals("", result);
    }

    // =========================================================
    // Test normalizePath()
    // =========================================================

    @Test
    @DisplayName("normalizePath: loại bỏ . và ..")
    void testNormalizePath() {
        // Xây path có chứa dấu chấm dư thừa
        String raw = FilePathUtils.joinPath("home", "user", "..", "user", ".", "docs");
        String result = FilePathUtils.normalizePath(raw);
        String expected = FilePathUtils.joinPath("home", "user", "docs");
        assertEquals(expected, result);
    }

    // =========================================================
    // Test isAbsolute()
    // =========================================================

    @Test
    @DisplayName("isAbsolute: đường dẫn tương đối → false")
    void testIsAbsolute_relative() {
        assertFalse(FilePathUtils.isAbsolute("reports/data.csv"));
        assertFalse(FilePathUtils.isAbsolute("data.csv"));
    }

    @Test
    @DisplayName("isAbsolute: đường dẫn tuyệt đối Unix → true")
    void testIsAbsolute_unixAbsolute() {
        // Chỉ chạy trên Linux/macOS
        org.junit.jupiter.api.Assumptions.assumeTrue(
                !System.getProperty("os.name").toLowerCase().contains("win"),
                "Unix-only test"
        );
        assertTrue(FilePathUtils.isAbsolute("/home/user/file.txt"));
    }
}