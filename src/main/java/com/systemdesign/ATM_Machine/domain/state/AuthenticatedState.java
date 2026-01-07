package com.systemdesign.ATM_Machine.domain.state;


import com.systemdesign.ATM_Machine.domain.card.ATMCard;
import com.systemdesign.ATM_Machine.domain.card.Pin;
import com.systemdesign.ATM_Machine.domain.context.ATMContext;
import com.systemdesign.ATM_Machine.service.TransactionService;

public class AuthenticatedState implements ATMState {

    private final TransactionService txService = new TransactionService();

    public void withdraw(ATMContext ctx, double amount) {
        txService.withdraw(ctx.session(), amount);
    }

    public void checkBalance(ATMContext ctx) {
        double balance = txService.checkBalance(ctx.session());
        System.out.println("Balance: " + balance);
    }

    public void changePin(ATMContext ctx, Pin oldPin, Pin newPin) {
        txService.changePin(ctx.session(), oldPin, newPin);
        System.out.println("PIN changed successfully");
    }

    public void ejectCard(ATMContext ctx) {
        ctx.endSession();
    }

    public void insertCard(ATMContext ctx, ATMCard card) {
        throw new IllegalStateException("Session already active");
    }

    public void authenticate(ATMContext ctx, Pin pin) {
        throw new IllegalStateException("Already authenticated");
    }
}

