package com.systemdesign.ATM_Machine.domain.card;


import java.util.Date;

public class ATMCard {

    private final String cardNumber;
    private final String customerName;
    private final Date expiryDate;

    public ATMCard(String cardNumber, String customerName, Date expiryDate) {
        this.cardNumber = cardNumber;
        this.customerName = customerName;
        this.expiryDate = expiryDate;
    }


}

