package com.ordercenter.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Notification {

    private final List<String> errors = new ArrayList<>();

    public void addError(String error) {
        errors.add(error);
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public List<String> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    public static Notification empty() {
        return new Notification();
    }
}
