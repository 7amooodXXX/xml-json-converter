package com.example.service;

public class FormatDetector {

    public enum Format {
        XML, JSON, UNKNOWN
    }

    public static Format detect(String content) {
        if (content == null || content.trim().isEmpty()) {
            return Format.UNKNOWN;
        }

        content = content.trim();

        if (content.startsWith("<")) {
            return Format.XML;
        }

        if (content.startsWith("{") || content.startsWith("[")) {
            return Format.JSON;
        }

        return Format.UNKNOWN;
    }
}
