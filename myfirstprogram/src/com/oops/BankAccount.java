package com.oops;

public class BankAccount {
	int accountNumber;
	String accountName;
	double amount;
	 
	
	BankAccount(int an, String anm, double at){
		this.accountNumber=an;
		this.accountName=anm;
		this.amount=at;
		
	
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}
	
	
	
	
	

	
	
	

}
