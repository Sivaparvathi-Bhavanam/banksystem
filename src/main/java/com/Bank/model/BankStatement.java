package com.Bank.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class BankStatement {
	
	/*Transaction-Id, Transaction_Amount, Balanace_amount, 
	Date_Of_Transaction, Time_Of_Transaction, Transaction_Type, User_Id*/
	
	private int transactionId;
	private double transactionamount;
	private double balanceamount;
	private LocalDate dateOfTransaction;
	private LocalTime timeOfTransaction;
	private String transactionType;
	private int userId;
	public BankStatement(int transactionId, double transactionamount, double balanceamount, LocalDate dateOfTransaction,
			LocalTime timeOfTransaction, String transactionType, int userId) {
		super();
		this.transactionId = transactionId;
		this.transactionamount = transactionamount;
		this.balanceamount = balanceamount;
		this.dateOfTransaction = dateOfTransaction;
		this.timeOfTransaction = timeOfTransaction;
		this.transactionType = transactionType;
		this.userId = userId;
	}
	public BankStatement() {
		// TODO Auto-generated constructor stub
	}
	/**
	 * @return the transactionId
	 */
	public int getTransactionId() {
		return transactionId;
	}
	/**
	 * @param transactionId the transactionId to set
	 */
	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}
	/**
	 * @return the transactionamount
	 */
	public double getTransactionamount() {
		return transactionamount;
	}
	/**
	 * @param transactionamount the transactionamount to set
	 */
	public void setTransactionamount(double transactionamount) {
		this.transactionamount = transactionamount;
	}
	/**
	 * @return the balanceamount
	 */
	public double getBalanceamount() {
		return balanceamount;
	}
	/**
	 * @param balanceamount the balanceamount to set
	 */
	public void setBalanceamount(double balanceamount) {
		this.balanceamount = balanceamount;
	}
	/**
	 * @return the dateOfTransaction
	 */
	public LocalDate getDateOfTransaction() {
		return dateOfTransaction;
	}
	/**
	 * @param dateOfTransaction the dateOfTransaction to set
	 */
	public void setDateOfTransaction(LocalDate dateOfTransaction) {
		this.dateOfTransaction = dateOfTransaction;
	}
	/**
	 * @return the timeOfTransaction
	 */
	public LocalTime getTimeOfTransaction() {
		return timeOfTransaction;
	}
	/**
	 * @param timeOfTransaction the timeOfTransaction to set
	 */
	public void setTimeOfTransaction(LocalTime timeOfTransaction) {
		this.timeOfTransaction = timeOfTransaction;
	}
	/**
	 * @return the transactionType
	 */
	public String getTransactionType() {
		return transactionType;
	}
	/**
	 * @param transactionType the transactionType to set
	 */
	public void setTransactionType(String transactionType) {
		this.transactionType = transactionType;
	}
	/**
	 * @return the userId
	 */
	public int getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(int userId) {
		this.userId = userId;
	}
	@Override
	public String toString() {
		return "BankStatement [transactionId=" + transactionId + ", transactionamount=" + transactionamount
				+ ", balanceamount=" + balanceamount + ", dateOfTransaction=" + dateOfTransaction
				+ ", timeOfTransaction=" + timeOfTransaction + ", transactionType=" + transactionType + ", userId="
				+ userId + "]";
	}
	
	

}
