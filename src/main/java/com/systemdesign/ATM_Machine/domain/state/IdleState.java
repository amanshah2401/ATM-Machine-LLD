package com.systemdesign.ATM_Machine.domain.state;


import com.systemdesign.ATM_Machine.domain.card.ATMCard;
import com.systemdesign.ATM_Machine.domain.card.Pin;
import com.systemdesign.ATM_Machine.domain.context.ATMContext;

public class IdleState implements ATMState {

    public void insertCard(ATMContext ctx, ATMCard card) {
        ctx.startSession(card);
        ctx.setState(new CardInsertedState());
    }

    public void authenticate(ATMContext ctx, Pin pin) {
        throw new IllegalStateException("Insert card first");
    }

    public void withdraw(ATMContext ctx, double amount) {
        throw new IllegalStateException("No card inserted");
    }

    public void checkBalance(ATMContext ctx) {
        throw new IllegalStateException("No card inserted");
    }

    public void changePin(ATMContext ctx, Pin oldPin, Pin newPin) {
        throw new IllegalStateException("No card inserted");
    }

    public void ejectCard(ATMContext ctx) {
        throw new IllegalStateException("No card to eject");
    }
}

