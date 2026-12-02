package com.amazon.locker.system.enums;

public enum Size {
    SMALL(1),
    MEDIUM(2),
    LARGE(4);

    private final int value;

    Size(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}