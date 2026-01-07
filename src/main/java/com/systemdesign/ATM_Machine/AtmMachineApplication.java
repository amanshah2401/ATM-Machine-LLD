package com.systemdesign.ATM_Machine;

import com.systemdesign.ATM_Machine.driver.ATMDriver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AtmMachineApplication {

	public static void main(String[] args) {
		SpringApplication.run(AtmMachineApplication.class, args);
        ATMDriver atmDriver=new ATMDriver();
        atmDriver.drive();
	}

}
