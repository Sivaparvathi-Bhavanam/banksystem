package com.Bank.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


import java.util.Scanner;

import com.Bank.DAO.BankStatementDAO;
import com.Bank.DAO.BankStatementDAOImp1;
import com.Bank.DAO.BankUserDAO;
import com.Bank.DAO.BankUserDAOImp1;
import com.Bank.Exception.BankUserException;
import com.Bank.model.BankStatement;
import com.Bank.model.BankUserDetails;

public class BankServiceImp1 implements BankUserService
{
	Scanner scanner=new Scanner(System.in);
	BankUserDAO bankUserDAO=new BankUserDAOImp1();
	BankUserDetails bankUserDetails;
 BankStatementDAO bankStatementDAO=new BankStatementDAOImp1();

	@Override
	public  void forSleep(String value) 
	{
	   for(int i=0;i<value.length();i++)
	   {
		   System.out.print(value.charAt(i));
		   try {
			Thread.sleep(100);
		} 
		   catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   }
	   System.out.println();
		
	}

	@Override

	public  void userRegistration() {
		List<BankUserDetails> allBankUserDetails=bankUserDAO.selectAllBankUserDetails();
		
		BankUserDetails bankUserDetails=new BankUserDetails();
		
		System.out.println("Enter Your Name");
	
		String name=scanner.next();
		bankUserDetails.setName(name);
		boolean emailStatus=true;
		while(emailStatus)
		{
			try
			{
		
		System.out.println("Enter Your emailid");
		String emailid=scanner.next();
		long emailCount=allBankUserDetails.stream().filter((user->user.getEmailid().equals(emailid))).count();
		if(emailCount==0)
		{
			bankUserDetails.setEmailid(emailid);
			emailStatus=false;
		}
		else
		{
			throw new BankUserException("Already email Exists");
		}
		String emailRegex = "^[a-zA-Z][a-zA-Z\\d._]*@[a-zA-Z]+\\.(com|org|net|edu|in)$";
		  if (emailid.matches(emailRegex)) {
	            
	            emailStatus=false;
	            bankUserDetails.setEmailid(emailid);
	        }
	        else
	        {
	            System.out.println(" Invalid emailid");
	        }
			}
			catch(BankUserException e)
		{
			System.out.println(e.getMsg());
		}
		}
	        
		boolean status=true;
		while(status)
		{
		try
		{
		System.out.println("Enter Your Mobile Number");
		long mobileNumber=scanner.nextLong();
		
		if(mobileNumber>=6000000000l && mobileNumber<=9999999999l)
		{
			
			
			long mobilenumberCount=allBankUserDetails.stream().filter((user->user.getMobilenumber()==mobileNumber)).count();
					
					if(mobilenumberCount==0)
					{
						status=false;
						bankUserDetails.setMobilenumber(mobileNumber);
					}
					else
					{
						throw new BankUserException("mobile number already exists");
					}
			bankUserDetails.setMobilenumber(mobileNumber);
			
		}
		else
		{
			throw new BankUserException("Invalid Mobile number");
		}
		}
		catch(BankUserException e)
		{
			System.out.println(e.getMsg());
		}
		}
		boolean panStatus=true;
		while(panStatus)
		{
			try
			{
		System.out.println("Enter Your PAN Number");
		String pan=scanner.next().trim();
		String regExp="[A-Z]{5}[0-9]{4}[A-Z]{1}";
		if(pan.matches(regExp))
		{
			//panStatus=false;
			int panNumberCount=(int) allBankUserDetails.stream().filter((user->user.getPannumber()==pan)).count();
			if(panNumberCount==0)
			{
				panStatus=false;
				//bankUserDetails.setPannumber(panNumberCount);
				
			}
			else
			{
				throw new BankUserException("pan number already exists");
			}
			//bankUserDetails.setPannumber(pan);
		}
		else
		{
			System.out.println("invalid pan number");
		}
			}
		catch(BankUserException e)
		{
			System.out.println(e.getMsg());
		}
		}
		
		boolean aadharStatus=true;
		while(aadharStatus)
		{
			
		try {
		System.out.println("Enter Your Aadhar number");
		long aadhar=scanner.nextLong();
		if(aadhar>=100000000000l&&aadhar<=99999999999999l)
		{
		aadharStatus=false;
		long aadharNumberCount=allBankUserDetails.stream().filter((user->user.getAadharnumber()==aadhar)).count();
		if(aadharNumberCount==0)
		{
			status=false;
			bankUserDetails.setAadharnumber(aadhar);
			
		}
		else
		{
			throw new BankUserException("aadhar number already exists ");
		}
		
		bankUserDetails.setAadharnumber(aadhar);
		}
		else
		{
			throw new BankUserException("Invalid aadhar number");
		}
		}
		catch(BankUserException e)
		{
			System.out.println(e.getMsg());
		}
		
		System.out.println("enter Your Address");
		String address=scanner.next();
		bankUserDetails.setAadress(address);
		boolean genderStatus=true;
		while(genderStatus)
		{
			try
			{
		
		System.out.println("Enter Your Gender");
		String gender=scanner.next();
		if(gender.equalsIgnoreCase("male")||gender.equalsIgnoreCase("female")||gender.equalsIgnoreCase("other"))
		{
			genderStatus=false;
			bankUserDetails.setGender(gender);
		}
		else
		{
			throw new BankUserException("Invalid gender data");
		}
			}
			catch(BankUserException e)
			{
				System.out.println(e.getMsg());
			}
		}
		System.out.println("enter amount");
		long amount=scanner.nextLong();
		bankUserDetails.setAmount(amount);
		bankUserDAO.insertBankUserDetails(bankUserDetails);
		
	}
	
	
	}

	@Override
	public void userLogin() {
		System.out.println("enter email id");
		String emailId=scanner.next();
		System.out.println("enter pin number");
		int pin=scanner.nextInt();
//		if(bankUserDAO.getUserDetailsByUsingEmailIdAndPassword(emailId, pin))
//		{
//			System.out.println("login successfull...);
//			
//		}
		 bankUserDetails=bankUserDAO.getUserDetailsByUsingEmailIdAndPassword(emailId, pin);
		if(bankUserDetails!=null)
		{
			if(bankUserDetails.getGender().equalsIgnoreCase("male"))
			{
				forSleep("Hello Mr. "+bankUserDetails.getName());
				userOperation();
			}
			else if(bankUserDetails.getGender().equalsIgnoreCase("female"))
			{
				forSleep("Hello Miss. "+bankUserDetails.getName());
				userOperation();
			}
		}
		else
		{
			System.out.println("invalid data");
		}
		
	}

	@Override
	public void userOperation() {
		System.out.println("enter \n 1.Debit"
				+ "\n 2.To Credit"
				+"\n 3.To Check Balance"
				+ "\n 4. To Mobile Number Transaction"
				+ "\n 5.to Cancel Account Request");
		switch(scanner.nextInt())
		{
		case 1:System.out.println("Debit");
		debit();
		break;
		case 2 :System.out.println("Credit");
		credit(bankUserDetails);
		break;
		case 3:System.out.println("check Balance");
		break;
		case 4:System.out.println("Mobile Number Transaction");
		break;
		case 5:System.out.println("Cancel Account Request");
		break;
		default:System.out.println("invalid option");
		break;
		}
		
	}

	@Override
	public void debit() {
		System.out.println("Enter your amount");
		double userAmount=scanner.nextDouble();
		double databaseAmount=bankUserDetails.getAmount();
		if(userAmount>=0)
		{
			if(userAmount<databaseAmount)
			{
				double balanceAmount=databaseAmount-userAmount;
				int result=bankUserDAO.updateAmountByUsingAccountNumber(balanceAmount,bankUserDetails.getAccountnumber());
				
					if(result>0)
					{
						
						BankStatement bankStatement=new BankStatement();
						bankStatement.setBalanceamount(balanceAmount);
						bankStatement.setTransactionamount(userAmount);
						bankStatement.setDateOfTransaction(LocalDate.now());
						bankStatement.setTimeOfTransaction(LocalTime.now());
						bankStatement.setTransactionType("debit");
						bankStatement.setUserId(bankUserDetails.getId());
						bankStatementDAO.insertStatementDetails(bankStatement);
					    System.out.println("amount debited successfully");
					}
				
					else
					{
						System.out.println("server 404");
					}
					
				}
				else
				{
					System.out.println("insuffiecient amount");
				}
	      }
		else
		{
			throw new BankUserException("invalid data");
		}
		
	}

	@Override
	public void credit(BankUserDetails bankUserDetails) {
	//	BankUserDetails bankUserDetails=new BankUserDetails();
		System.out.println("enter your amount");
		double creditAmount=scanner.nextDouble();
		double databaseAmount=bankUserDetails.getAccountnumber();
		if(creditAmount>=0)
		{
		double totalAmount=creditAmount+bankUserDetails.getAmount();
		int result=bankUserDAO.updateAmountByUsingAccountNumber(totalAmount,bankUserDetails.getAccountnumber());
		{
			if(result>0)
			{
			//	BankStatementDAO bankStatementDAO;
				BankStatement bankStatement=new BankStatement();
				bankStatement.setBalanceamount(totalAmount);
				bankStatement.setTransactionamount(creditAmount);
				bankStatement.setDateOfTransaction(LocalDate.now());
				bankStatement.setTimeOfTransaction(LocalTime.now());
				bankStatement.setTransactionType("credit");
				bankStatement.setUserId(bankUserDetails.getId());
				bankStatementDAO.insertStatementDetails(bankStatement);
				System.out.println("amount credited successfully");
			}
			
			else
			{
				System.out.println("server 404");
			}
		}
	}
	else
	{
		throw new BankUserException("invalid amount");
	}
		}


	
		
		
	}

	
	

//
