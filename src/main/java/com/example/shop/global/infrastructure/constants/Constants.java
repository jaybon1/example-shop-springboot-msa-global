package com.example.shop.global.infrastructure.constants;

public class Constants {

    public static class Regex {
        public static final String USERNAME = "^[a-z0-9_]{3,20}$"; // 3~20자 영소문자, 숫자, 언더바(_)
        public static final String MARKDOWN = "(\\*\\*|\\*|_|#|`{1,3}|~{2}|-{3,}|>{1,}|\\[.*?\\]\\(.*?\\)|!\\[.*?\\]\\(.*?\\)|\\n)";
        public static final String MARKDOWN_IMAGE = "!\\[[^\\]]*\\]\\(([^)]+)\\)";
        public static final String VALID_IMAGE_EXTENSION = "([^\\s]+(\\.(?i)(jpg|jpeg|png|gif))$)";
    }

    public enum ApiCode {
        SUCCESS,
        MISSING_SERVLET_REQUEST_PARAMETER_EXCEPTION,
        BIND_EXCEPTION,
        CONSTRAINT_VIOLATION_EXCEPTION,
        HTTP_MESSAGE_NOT_READABLE_EXCEPTION,
        HTTP_REQUEST_METHOD_NOT_SUPPORT_EXCEPTION,
        METHOD_ARGUMENT_TYPE_MISMATCH_EXCEPTION,
        CONVERSION_FAILED_EXCEPTION,
        EXCEPTION;
    }

}
