package com.Bank.Exception;

public class BankUserException extends RuntimeException  
{
	private String msg;
	
	
	public BankUserException(String msg)
	{
		this.msg=msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getMsg() 
	{
		return msg;
		
	}
	

}
