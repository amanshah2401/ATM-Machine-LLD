package com.systemdesign.ATM_Machine.service;


import com.systemdesign.ATM_Machine.domain.account.BankAccount;
import com.systemdesign.ATM_Machine.domain.card.Pin;
import com.systemdesign.ATM_Machine.domain.session.ATMSession;
import com.systemdesign.ATM_Machine.infrastructure.AccountRepository;

public class TransactionService {

    private final AccountRepository repo = new AccountRepository();

    public void withdraw(ATMSession session, double amount) {
        ensureAuthenticated(session);
        BankAccount account = repo.findByCard(session.card());
        account.withdraw(amount);
        System.out.println("Cash dispensed: " + amount);
    }

    public double checkBalance(ATMSession session) {
        ensureAuthenticated(session);
        return repo.findByCard(session.card()).balance();
    }

    public void changePin(ATMSession session, Pin oldPin, Pin newPin) {
        ensureAuthenticated(session);
        repo.findByCard(session.card()).changePin(oldPin, newPin);
    }

    private void ensureAuthenticated(ATMSession session) {
        if (!session.isAuthenticated()) {
            throw new IllegalStateException("Not authenticated");
        }
    }
}

