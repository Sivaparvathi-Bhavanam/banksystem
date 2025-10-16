package com.Bank.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.Bank.model.BankUserDetails;

public class BankUserDAOImp1 implements BankUserDAO {
	private static final String url="jdbc:mysql://localhost:3306/teca64_advancejava?user=root&password=12345";
	private static final String insert="insert into bank_user_details(user_name, user_emailId, user_Aadhar_number, user_PAN_number, user_mobile_number, user_Address, user_gender , status, Amount)"
			+"values(?,?,?,?,?,?,?,?,?)";
	private static String select_All="select * from bank_user_details ";
	private static final String update="update bank_user_details set user_pin=?,user_Account_number=?,status=? where user_id=?";
	private static final String user_login="select * from bank_user_details where  user_emailId=? and user_pin=?";
	private static final String debit_amount="update bank_user_details set Amount=? where user_Account_number=? ";
	
	
	@Override
	public void insertBankUserDetails(BankUserDetails bankUserDetails) {
		try {
			Connection connection=DriverManager.getConnection(url);
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setString(1, bankUserDetails.getName());
			preparedStatement.setString(2, bankUserDetails.getEmailid());
			preparedStatement.setLong(3, bankUserDetails.getAadharnumber());
			preparedStatement.setString(4, bankUserDetails.getPannumber());
			preparedStatement.setLong(5, bankUserDetails.getMobilenumber());
			preparedStatement.setString(6, bankUserDetails.getAadress());
			preparedStatement.setString(7, bankUserDetails.getGender());
			preparedStatement.setString(8, "pending");
			preparedStatement.setDouble(9, bankUserDetails.getAmount());
			int result=preparedStatement.executeUpdate();
			if(result!=0)
			{
			System.out.println(bankUserDetails.getName()+  "Registration successfully");	
			}
			else
			{
				System.out.println("Server Error 404");
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	
	@Override
	public List<BankUserDetails> selectAllBankUserDetails() {
		try {
			Connection connection=DriverManager.getConnection(url);
			PreparedStatement preparedStatement=connection.prepareStatement(select_All);
			ResultSet resultSet=preparedStatement.executeQuery();
			List<BankUserDetails> list=new ArrayList<BankUserDetails>();
			if(resultSet.isBeforeFirst())
			{
				while(resultSet.next())
				{
					
					BankUserDetails bankUserDetails=new BankUserDetails();
					bankUserDetails.setId(resultSet.getInt("user_id"));
					bankUserDetails.setEmailid(resultSet.getString("user_emailId"));
					bankUserDetails.setAadharnumber(resultSet.getLong("user_Aadhar_number"));
					//bankUserDetails.setPannumber(resultSet.getString("user_PAN_number"));
					bankUserDetails.setMobilenumber(resultSet.getLong("user_mobile_number"));
					bankUserDetails.setStatus(resultSet.getString("status"));
					bankUserDetails.setName(resultSet.getString("user_name"));
					
					
					list.add(bankUserDetails);
					
				}
				return list;
			}
			else
			{
				return null;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
		
	
		
	}


	@Override
	public int updatePinAndAccountNumber(int pin, int accountNumber,int id) {
		try {
			Connection connection=DriverManager.getConnection(url);
			PreparedStatement preparedStatement=connection.prepareStatement(update);
			preparedStatement.setInt(1,pin);
			preparedStatement.setInt(2, accountNumber);
			preparedStatement.setString(3, "Accepted");
			preparedStatement.setInt(4, id);
			return preparedStatement.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return 0;
	
		
	}


	@Override
	public BankUserDetails  getUserDetailsByUsingEmailIdAndPassword(String emailId, int pin) {
		try {
			Connection connection=DriverManager.getConnection(url);
			PreparedStatement preparedStatement=connection.prepareStatement(user_login);
			preparedStatement.setString(1, emailId);
			preparedStatement.setInt(2, pin);
			ResultSet resultSet=preparedStatement.executeQuery();
			if(resultSet.next())
			{
				 BankUserDetails bankUserDetails =new BankUserDetails();
				bankUserDetails.setName(resultSet.getString("user_name"));
				bankUserDetails.setGender(resultSet.getString("user_gender"));
				bankUserDetails.setAccountnumber(resultSet.getInt("user_account_number"));
				bankUserDetails.setAmount(resultSet.getDouble("amount"));
				bankUserDetails.setId(resultSet.getInt("user_id"));
				return bankUserDetails;
			}
			else
			{
				return null;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
		
	}


	@Override
	public int updateAmountByUsingAccountNumber(double balanceAmount, int accountnumber) {
		try {
			Connection connection=DriverManager.getConnection(url);
			PreparedStatement preparedStatement=connection.prepareStatement(debit_amount);
			preparedStatement.setDouble(1, balanceAmount);
			preparedStatement.setInt(2, accountnumber);
			return preparedStatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return 0;
	}
	

}




