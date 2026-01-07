package com.systemdesign.ATM_Machine.facade;


import com.systemdesign.ATM_Machine.domain.card.ATMCard;
import com.systemdesign.ATM_Machine.domain.card.Pin;
import com.systemdesign.ATM_Machine.domain.context.ATMContext;

import java.util.Date;

public class ATMFacade {

    private final ATMContext atm = new ATMContext();

    public void insertCard(String cardNumber,String customerName, Date expiryDate) {
        atm.insertCard(new ATMCard(cardNumber, customerName, expiryDate));
    }

    public void authenticate(String pin) {
        atm.authenticate(new Pin(pin));
    }

    public void withdraw(double amount) {
        atm.withdraw(amount);
    }

    public void checkBalance() {
        atm.checkBalance();
    }

    public void changePin(String oldPin, String newPin) {
        atm.changePin(new Pin(oldPin), new Pin(newPin));
    }

    public void ejectCard() {
        atm.ejectCard();
    }
}

