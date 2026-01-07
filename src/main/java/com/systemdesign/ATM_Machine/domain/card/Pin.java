package com.systemdesign.ATM_Machine.domain.card;


public class Pin {

    private final String value;

    public Pin(String value) {
        this.value = value;
    }

    public boolean matches(Pin other) {
        return this.value.equals(other.value);
    }
}

