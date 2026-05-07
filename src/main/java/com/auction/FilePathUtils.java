package com.auction;

import java.nio.file.Path;
import java.nio.file.Paths;

public class FilePathUtils {

    public static String joinPath(String first, String...more) {
        // Paths.get() dùng File.separator của OS hiện tại
        Path result = Paths.get(first, more);
        return result.toString();
    }

    public static String getFileName(String fullPath) {
        Path path = Paths.get(fullPath);
        Path fileName = path.getFileName();
        return (fileName != null) ? fileName.toString() : "";
    }

    public static String getParentDir(String fullPath) {
        Path path = Paths.get(fullPath);
        Path parent = path.getParent();
        return (parent != null) ? parent.toString() : "";
    }

    public static String normalizePath(String rawPath) {
        return Paths.get(rawPath).normalize().toString();
    }
    
    public static boolean isAbsolute(String path) {
        return Paths.get(path).isAbsolute();
    }
}