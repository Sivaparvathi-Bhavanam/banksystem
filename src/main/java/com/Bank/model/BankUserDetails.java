package com.Bank.model;

public class BankUserDetails {
	private int id;
	private String name;
	private String emailid;
	private long aadharnumber;
	private String pannumber;
	private long mobilenumber;
	private String aadress;
	private String gender;
	private double amount;
	private int pin;
	private int accountnumber;
	private String status;
	public BankUserDetails()
	{
		
	}
	
	
	

	public BankUserDetails(int id, String name, String emailid, long aadharnumber, String pannumber, long mobilenumber,
			String aadress, String gender, double amount, int pin, int accountnumber, String status) {
		
		this.id = id;
		this.name = name;
		this.emailid = emailid;
		this.aadharnumber = aadharnumber;
		this.pannumber = pannumber;
		this.mobilenumber = mobilenumber;
		this.aadress = aadress;
		this.gender = gender;
		this.amount = amount;
		this.pin = pin;
		this.accountnumber = accountnumber;
		this.status = status;
	}




	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}




	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}




	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}




	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}




	/**
	 * @return the emailid
	 */
	public String getEmailid() {
		return emailid;
	}




	/**
	 * @param emailid the emailid to set
	 */
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}




	/**
	 * @return the aadharnumber
	 */
	public long getAadharnumber() {
		return aadharnumber;
	}




	/**
	 * @param aadharnumber the aadharnumber to set
	 */
	public void setAadharnumber(long aadharnumber) {
		this.aadharnumber = aadharnumber;
	}




	/**
	 * @return the pannumber
	 */
	public String getPannumber() {
		return pannumber;
	}




	/**
	 * @param  the pannumber to set
	 */
	public void setPannumber() {
		this.pannumber = pannumber;
	}




	/**
	 * @return the mobilenumber
	 */
	public long getMobilenumber() {
		return mobilenumber;
	}




	/**
	 * @param mobilenumber the mobilenumber to set
	 */
	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}




	/**
	 * @return the aadress
	 */
	public String getAadress() {
		return aadress;
	}




	/**
	 * @param aadress the aadress to set
	 */
	public void setAadress(String aadress) {
		this.aadress = aadress;
	}




	/**
	 * @return the gender
	 */
	public String getGender() {
		return gender;
	}




	/**
	 * @param gender the gender to set
	 */
	public void setGender(String gender) {
		this.gender = gender;
	}




	/**
	 * @return the amount
	 */
	public double getAmount() {
		return amount;
	}




	/**
	 * @param amount the amount to set
	 */
	public void setAmount(double amount) {
		this.amount = amount;
	}




	/**
	 * @return the pin
	 */
	public int getPin() {
		return pin;
	}




	/**
	 * @param pin the pin to set
	 */
	public void setPin(int pin) {
		this.pin = pin;
	}




	/**
	 * @return the accountnumber
	 */
	public int getAccountnumber() {
		return accountnumber;
	}




	/**
	 * @param accountnumber the accountnumber to set
	 */
	public void setAccountnumber(int accountnumber) {
		this.accountnumber = accountnumber;
	}




	



	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}




	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "BankUserDetails [id=" + id + ", name=" + name + ", emailid=" + emailid + ", aadharnumber="
				+ aadharnumber + ", pannumber=" + pannumber + ", mobilenumber=" + mobilenumber + ", aadress=" + aadress
				+ ", gender=" + gender + ", amount=" + amount + ", pin=" + pin + ", accountnumber=" + accountnumber
				+ ", status=" + status + "]";
	}

	
	
	
	
	

}


