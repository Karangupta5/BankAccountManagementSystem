package bank.model;

import bank.exception.*;

public abstract class Account {
	private long accountNumber;
	private String customerName;
	protected double balance;
	
	public Account() {
		
	}
	public Account(long accNo,String name,double opeingBalance) {
		this.accountNumber=accNo;
		this.customerName=name;
		this.balance=opeingBalance;
	}
	public long getAccountNumber() {
		return accountNumber;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void Deposit(double amount) throws NegativeAmountException {
		if(amount<0) throw new NegativeAmountException("Deposit Amount must be greater than zero");
		balance+=amount;
		System.out.println("Amount ₹"+ amount +"Deposited Successfully");
	}
	public abstract void withdraw(double amount) throws NegativeAmountException,InsuffiecientBalanceException;
	@Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", customerName=" + customerName + ", balance=" + balance
				+ "]";
	} 
	
	
	
}
