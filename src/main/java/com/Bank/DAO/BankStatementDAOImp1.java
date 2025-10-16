package com.Bank.DAO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;

import com.Bank.model.BankStatement;

public class BankStatementDAOImp1 implements BankStatementDAO 
{
	private static final String url="jdbc:mysql://localhost:3306/teca64_advancejava?user=root&password=12345";
        private static final String insert="insert into Bank_Statement (Transaction_Amount, Balanace_amount,"
        		+ " Date_Of_Transaction, Time_Of_Transaction, Transaction_Type, User_Id) "
        		+ " values(?,?,?,?,?,?)";
	@Override
	public int insertStatementDetails(BankStatement bankStatement) {
		try {
			Connection connection=DriverManager.getConnection(url);
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setDouble(1, bankStatement.getTransactionamount());
			preparedStatement.setDouble(2,bankStatement.getBalanceamount() );
			preparedStatement.setDate(3, Date.valueOf(bankStatement.getDateOfTransaction()));
			preparedStatement.setTime(4,Time.valueOf(bankStatement.getTimeOfTransaction()));
			preparedStatement.setString(5, bankStatement.getTransactionType());
			preparedStatement.setInt(6, bankStatement.getUserId());
		     return preparedStatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			 
		}
		return 0;
		
		
	}
	
	
	
	

}
