package com.Bank.Service;

import com.Bank.model.BankUserDetails;

public interface BankUserService {
	void forSleep(String value);
	void userRegistration();
	void userLogin();
	
	//void credit();
	void debit();
	void userOperation();
	void credit(BankUserDetails bankUserDetails);

}
