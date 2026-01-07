package com.systemdesign.ATM_Machine.domain.state;

import com.systemdesign.ATM_Machine.domain.card.ATMCard;
import com.systemdesign.ATM_Machine.domain.card.Pin;
import com.systemdesign.ATM_Machine.domain.context.ATMContext;

public interface ATMState {

    void insertCard(ATMContext ctx, ATMCard card);
    void authenticate(ATMContext ctx, Pin pin);
    void withdraw(ATMContext ctx, double amount);
    void checkBalance(ATMContext ctx);
    void changePin(ATMContext ctx, Pin oldPin, Pin newPin);
    void ejectCard(ATMContext ctx);
}

