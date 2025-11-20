package bank.model;

import bank.exception.InsuffiecientBalanceException;
import bank.exception.NegativeAmountException;

public class SavingAccount extends Account {

	private double interestRate,minBalance;
	
	
	public SavingAccount() {
		
	}

	public SavingAccount(long accNo,String name,double opeingBalance,double interestRate, double minimumBalance) {
		super(accNo,name,opeingBalance,"Savings");
		this.interestRate = interestRate;
		this.minBalance = minimumBalance;
	}
	
	@Override
	public void withdraw(double amount)throws NegativeAmountException,InsuffiecientBalanceException{
			if(amount<=0) throw new NegativeAmountException("Amount can't be negative or zero");
			if(balance-amount<minBalance) throw new InsuffiecientBalanceException("Withdrawal denied! Balance cannot go below minimum balance: "+ minBalance);
		    balance=balance-amount;
		    System.out.println("₹ "+amount +"amount withdrawn successfully");
	}
	
	
	
	
	

}
