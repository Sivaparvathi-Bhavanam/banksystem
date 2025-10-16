package com.Bank;
import java.util.Scanner;

import com.Bank.Service.AdminService;
import com.Bank.Service.AdminServiceImp;
import com.Bank.Service.BankServiceImp1;
import com.Bank.Service.BankUserService;
import com.Bank.model.BankUserDetails;
public class App 
{
	
    private static final BankUserDetails BankUserDetails = null;

	public static void main( String[] args )
    {
    	Scanner scanner=new Scanner(System.in);
    	BankUserService bankUserService=new BankServiceImp1();
    	AdminService adminService=new AdminServiceImp();
    	
    	bankUserService.forSleep("Welcome to Bank management system");
        
        boolean status=true;
        while(status)
        {
        System.out.println("\n Enter 1. for user Registration...   \nEnter 2. for Admin Login...  \n Enter 3. for User Login...");
        
        
        switch(scanner.nextInt())
        {
        
        case 1:bankUserService.forSleep("user Registration");
        bankUserService.userRegistration();
        break;
        case 2:bankUserService.forSleep("Admin Login");
        adminService.adminLogin();
        
        break;
        case 3:bankUserService.forSleep("User Login");
        bankUserService.userLogin();  
    //    bankUserService.userOperation(BankUserDetails);
        break;
        default:bankUserService.forSleep("Invalid option");
       
        break;
        }
        System.out.println("Do you want to continue \n YES or \n NO");
        if(scanner.next().equalsIgnoreCase("YES"))
        {
        	status=true;
        }
        else
        {
        	bankUserService.forSleep("😊😊😊 Thank You😊😊😊😊");
        	status=false;
        }
        
    }
  }
}                 
