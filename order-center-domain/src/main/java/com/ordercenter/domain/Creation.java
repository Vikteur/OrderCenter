package com.ordercenter.domain;

import lombok.Getter;

@Getter
public class Creation<T> {

    private final T value;
    private final Notification notification;

    private Creation(T value, Notification notification) {
        this.value = value;
        this.notification = notification;
    }

    public static <T> Creation<T> of(T value, Notification notification) {
        return new Creation<>(value, notification);
    }

    public boolean isValid() {
        return !notification.hasErrors();
    }
}
