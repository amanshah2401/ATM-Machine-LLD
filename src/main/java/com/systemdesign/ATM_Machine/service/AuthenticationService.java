package com.systemdesign.ATM_Machine.service;


import com.systemdesign.ATM_Machine.domain.account.BankAccount;
import com.systemdesign.ATM_Machine.domain.card.Pin;
import com.systemdesign.ATM_Machine.domain.session.ATMSession;
import com.systemdesign.ATM_Machine.infrastructure.AccountRepository;

public class AuthenticationService {

    private final AccountRepository repo = new AccountRepository();

    public void authenticate(ATMSession session, Pin pin) {
        BankAccount account = repo.findByCard(session.card());
        if (!account.verifyPin(pin)) {
            throw new IllegalStateException("Invalid PIN");
        }
        session.authenticate();
    }
}
