package com.systemdesign.ATM_Machine.domain.state;


import com.systemdesign.ATM_Machine.domain.card.ATMCard;
import com.systemdesign.ATM_Machine.domain.card.Pin;
import com.systemdesign.ATM_Machine.domain.context.ATMContext;
import com.systemdesign.ATM_Machine.service.AuthenticationService;

public class CardInsertedState implements ATMState {

    private final AuthenticationService authService = new AuthenticationService();

    public void authenticate(ATMContext ctx, Pin pin) {
        authService.authenticate(ctx.session(), pin);
        ctx.setState(new AuthenticatedState());
    }

    public void insertCard(ATMContext ctx, ATMCard card) {
        throw new IllegalStateException("Card already inserted");
    }

    public void withdraw(ATMContext ctx, double amount) {
        throw new IllegalStateException("Authenticate first");
    }

    public void checkBalance(ATMContext ctx) {
        throw new IllegalStateException("Authenticate first");
    }

    public void changePin(ATMContext ctx, Pin oldPin, Pin newPin) {
        throw new IllegalStateException("Authenticate first");
    }

    public void ejectCard(ATMContext ctx) {
        ctx.endSession();
    }
}

