package com.systemdesign.ATM_Machine.domain.session;


import com.systemdesign.ATM_Machine.domain.card.ATMCard;

public class ATMSession {

    private final ATMCard card;
    private boolean authenticated;

    public ATMSession(ATMCard card) {
        this.card = card;
        this.authenticated = false;
    }

    public void authenticate() {
        this.authenticated = true;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public ATMCard card() {
        return card;
    }
}
