package com.systemdesign.ATM_Machine.infrastructure;


import com.systemdesign.ATM_Machine.domain.account.BankAccount;
import com.systemdesign.ATM_Machine.domain.card.ATMCard;
import com.systemdesign.ATM_Machine.domain.card.Pin;

public class AccountRepository {

    public BankAccount findByCard(ATMCard card) {
        // Mocked backend lookup
        return new BankAccount(50_000, new Pin("1234"));
    }
}

