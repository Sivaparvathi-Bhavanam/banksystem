package com.Bank.Service;

import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

import com.Bank.DAO.AdminDAO;
import com.Bank.DAO.AdminDAOImp;
import com.Bank.DAO.BankUserDAO;
import com.Bank.DAO.BankUserDAOImp1;
import com.Bank.model.BankUserDetails;

public class AdminServiceImp implements AdminService
{
    AdminDAO adminDAO=new AdminDAOImp();
    
	Scanner scanner=new Scanner(System.in);
	BankUserDAO bankUserDAO=new BankUserDAOImp1();
	List<BankUserDetails> allBankUserDetails;
	int count=1;
	
	@Override
	public void adminLogin() {
		allBankUserDetails=bankUserDAO.selectAllBankUserDetails();
		System.out.println("Enter Admin Emailid");
       String emailId=scanner.next();
		System.out.println("Enter Admin Password");
		String password=scanner.next();
		if(adminDAO.getAdminDetailsByUsingEmailidAbdPassword(emailId, password))
		{
			System.out.println("Enter \n 1. to Get All UserDetails"
					+ "/n 2.to get all account request details"
					+ "/n3. to get all account closing request details");
			switch(scanner.nextInt())
			{
			case 1:System.out.println("to Get All User Details");
			break;
			case 2:System.out.println("to Get All Account Request Details ");
			acceptAllAccountRequestDetails();
			break;
			case 3:System.out.println("to get All Account Closing Request Details");
			default:
				break;
			}
		}
		
		
		
	}
	@Override
	public void acceptAllAccountRequestDetails() {
		/* to get bank user details if status is pending*/
		List<BankUserDetails> listOfPendingData=allBankUserDetails.stream()
				.filter((user->user.getStatus().equals("pending")))
				.collect(Collectors.toList());
		
		/*all pending details*/
		
		listOfPendingData.forEach((pendingData)->{
			System.out.println("s.no "+count++);
			System.out.println("user name :"+pendingData.getName());
			System.out.println("user email id :"+pendingData.getEmailid());
			System.out.println("user status :"+pendingData.getStatus());
			long aadharNumber=pendingData.getAadharnumber();
			String aa=aadharNumber+"";
			
			System.out.println("user aadhar number:"+aa.substring(0,4)+"*****"+aa.substring(9,12));
			long m=pendingData.getMobilenumber();
			String mb=m+"";
			System.out.println("user mobile number:"+
			mb.substring(0,3)+"****"+mb.substring(7,10));
			System.out.println("**---***----****-------******");
					
		});
		System.out.println("enter s.no to select user details");
		int sNo=scanner.nextInt();
		BankUserDetails bankUserDetails=listOfPendingData.get(sNo-1);
		System.out.println(bankUserDetails);
		System.out.println("enter \n 1. To Accept\n2.To reject");
		switch(scanner.nextInt())
		{
		case 1:
			System.out.println("Accept");
			acceptUserRequest(bankUserDetails);
			
			break;
		case 2:
			System.out.println("Reject");
			break;
			default:
				System.out.println("invalid option");
				break;
		}
	}
	@Override
	public void acceptUserRequest(BankUserDetails bankUserDetails) {
		Random random=new Random();
		int pin=random.nextInt(10000);
		if(pin<1000)
		{
			pin+=1000;
		}
		int accountNumber=random.nextInt(10000000);
		if(accountNumber<1000000)
		{
			accountNumber+=1000000;
		}
		int result=bankUserDAO.updatePinAndAccountNumber(pin,accountNumber,bankUserDetails.getId());
		if(result>0)
		{
			System.out.println(bankUserDetails.getName()+"Account Accepted successfullt......");
			System.out.println("with the account number is: "+accountNumber);
			System.out.println("with the pin number: "+pin);
			
		}
		else
		{
			
		}
		
		
	}
	@Override
	public void rejectUserRequest() {
		// TODO Auto-generated method stub
		
	}
	

}


//to take the query from java application 