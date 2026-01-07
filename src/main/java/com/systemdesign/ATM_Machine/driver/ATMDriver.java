package com.systemdesign.ATM_Machine.driver;


import com.systemdesign.ATM_Machine.facade.ATMFacade;

public class ATMDriver {

    public void drive() {

        ATMFacade atm = new ATMFacade();

        atm.insertCard("CARD-123", "John Doe", null);
        atm.authenticate("1234");

        atm.checkBalance();
        atm.withdraw(5000);
        atm.changePin("1234", "9999");

        atm.ejectCard();
    }
}

