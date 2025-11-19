package bank.model;

import bank.exception.InsuffiecientBalanceException;
import bank.exception.NegativeAmountException;

public class CurrentAccount extends Account {

	private double overDraftLimit;
	public CurrentAccount(long accNo,String name,double opeingBalance,double overDrLimit) {
		super(accNo,name,opeingBalance);
		this.overDraftLimit=overDrLimit;
	}

	@Override
	public void withdraw(double amount) throws NegativeAmountException, InsuffiecientBalanceException {
		if(amount<=0)    throw new NegativeAmountException("Withdrawal amount must be positive!");
		if(balance-amount<(-1*overDraftLimit)) throw new InsuffiecientBalanceException("Withdrawal denied! Balance cannot go below over draft Limit: "+ overDraftLimit);
		balance-=amount;
	}

}
