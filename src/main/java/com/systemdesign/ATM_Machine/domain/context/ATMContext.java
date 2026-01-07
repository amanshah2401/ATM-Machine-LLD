package com.systemdesign.ATM_Machine.domain.context;


import com.systemdesign.ATM_Machine.domain.card.ATMCard;
import com.systemdesign.ATM_Machine.domain.card.Pin;
import com.systemdesign.ATM_Machine.domain.session.ATMSession;
import com.systemdesign.ATM_Machine.domain.state.*;

public class ATMContext {

    private ATMState state;
    private ATMSession session;

    public ATMContext() {
        this.state = new IdleState();
    }

    public void setState(ATMState state) {
        this.state = state;
    }

    public void startSession(ATMCard card) {
        this.session = new ATMSession(card);
    }

    public ATMSession session() {
        return session;
    }

    public void endSession() {
        this.session = null;
        this.state = new IdleState();
    }

    // Delegation
    public void insertCard(ATMCard card) {
        state.insertCard(this, card);
    }

    public void authenticate(Pin pin) {
        state.authenticate(this, pin);
    }

    public void withdraw(double amount) {
        state.withdraw(this, amount);
    }

    public void checkBalance() {
        state.checkBalance(this);
    }

    public void changePin(Pin oldPin, Pin newPin) {
        state.changePin(this, oldPin, newPin);
    }

    public void ejectCard() {
        state.ejectCard(this);
    }
}

