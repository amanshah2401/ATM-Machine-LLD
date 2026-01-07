package com.systemdesign.ATM_Machine.domain.account;


import com.systemdesign.ATM_Machine.domain.card.Pin;

public class BankAccount {

    private double balance;
    private String accountNumber;
    private Pin pin;

    public BankAccount(double balance, Pin pin) {
        this.balance = balance;
        this.pin = pin;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        if (balance < amount) {
            throw new IllegalStateException("Insufficient balance");
        }
        balance -= amount;
    }

    public double balance() {
        return balance;
    }

    public void changePin(Pin oldPin, Pin newPin) {
        if (!pin.matches(oldPin)) {
            throw new IllegalStateException("Incorrect old PIN");
        }
        this.pin = newPin;
    }

    public boolean verifyPin(Pin pin) {
        return this.pin.matches(pin);
    }
}

