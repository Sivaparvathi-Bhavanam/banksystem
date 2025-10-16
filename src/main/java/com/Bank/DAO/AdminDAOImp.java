package com.Bank.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAOImp  implements AdminDAO{
   
	private static final String url="jdbc:mysql://localhost:3306/teca64_advancejava?user=root&password=12345";
	private static final String admin_Login="select *from  admindetails where Admin_Emailid=? and Admin_password=?";
	@Override
	public boolean getAdminDetailsByUsingEmailidAbdPassword(String emailId,String password) {
		try {
			Connection connection=DriverManager.getConnection(url);
			PreparedStatement preparedStatement=connection.prepareStatement(admin_Login);
			preparedStatement.setString(1,emailId);
			preparedStatement.setString(2, password);
			ResultSet resultSet=preparedStatement.executeQuery();
			if(resultSet.next())
			{
			return true;	
			}
			else
			{
				return false;
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		return false;
	}

}
