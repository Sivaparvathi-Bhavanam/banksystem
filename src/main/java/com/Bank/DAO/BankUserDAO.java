package com.Bank.DAO;

import java.util.List;


import com.Bank.model.BankUserDetails;

public interface BankUserDAO {
	void insertBankUserDetails(BankUserDetails bankUserDetails);
	 List<BankUserDetails> selectAllBankUserDetails();
	 int  updatePinAndAccountNumber(int pin,int accountNumber,int id);
	 BankUserDetails getUserDetailsByUsingEmailIdAndPassword(String emailId,int pin);
	int updateAmountByUsingAccountNumber(double balanceAmount, int accountnumber);

	 
	 

}
