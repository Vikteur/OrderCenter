package com.ordercenter.domain;

public final class StringValidator {

    private StringValidator() {
    }

    public static void notBlank(String field, String value, Notification notification) {
        if (value == null || value.isBlank()) {
            notification.addError(field + " must not be blank");
        }
    }
}
