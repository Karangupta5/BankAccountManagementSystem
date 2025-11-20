package bank.service;

import java.util.*;
import bank.exception.*;
import bank.model.*;

public class BankService implements BankOperations {
	
	private List<Account> accounts = new ArrayList<>();
    private long nextAccountNumber = 1000001;    

    private long generateAccountNumber() {
        return nextAccountNumber++;
    }

	@Override
	public Account openAccount(String type, String name, double openingBalance,double... extraParams)
			throws NegativeAmountException {
		
		Account a=null;
		
		if (openingBalance < 0)  throw new NegativeAmountException("Opening balance cannot be negative.");
		
		long accNo = generateAccountNumber();
		
		if(type.equalsIgnoreCase("Savings")) {
			if (extraParams.length < 2) throw new IllegalArgumentException("SavingsAccount needs: interestRate, minimumBalance");
			double interestRate=extraParams[0];
			double minimumBalance=extraParams[1];
			a=new SavingAccount(accNo,name,openingBalance,interestRate,minimumBalance);
		    }
		else if(type.equalsIgnoreCase("Current")) {
			if(extraParams.length<1) throw new IllegalArgumentException("CurrentAccount needs: overDraftLimit");
			double overDraftLimit=extraParams[0];
			a=new CurrentAccount(accNo,name,openingBalance,overDraftLimit);
		    }
		else throw new IllegalArgumentException("Invalid account type: " + type);
		accounts.add(a);
		return a;
	}

	@Override
	public void closeAccount(long accountNumber) throws InvalidAccountException {
		Account a=getAccount(accountNumber);
		if (!accounts.remove(a)) {
            throw new InvalidAccountException("Cannot close: Account does not exist.");
        }
	}

	@Override
	public Account getAccount(long accountNumber) throws InvalidAccountException {
		if(accountNumber<1000000) throw new InvalidAccountException("The AccountNumber is invalid");
		for(Account a:accounts)	if(a.getAccountNumber()==accountNumber) return a;
		return null;
	}

	@Override
	public List<Account> getAllAccounts() {
		return List.copyOf(accounts);
	}

	@Override
	public void deposit(long accountNumber, double amount) throws InvalidAccountException, NegativeAmountException {
		if(amount<=0) throw new NegativeAmountException("The amount can't be negative");
		Account a=getAccount(accountNumber);
		a.Deposit(amount);
	}

	@Override
	public void withdraw(long accountNumber, double amount) throws InvalidAccountException, NegativeAmountException, InsuffiecientBalanceException {
		Account acc =getAccount(accountNumber);
        acc.withdraw(amount);
	}

	@Override
	public void transfer(long fromAcc, long toAcc, double amount)
			throws InvalidAccountException, NegativeAmountException, InsuffiecientBalanceException {
		if(amount<0)  throw new NegativeAmountException("Transfer amount cannot be negative.");
        Account sender  =getAccount(fromAcc);
        Account receiver=getAccount(toAcc);
        sender.withdraw(amount);

        receiver.Deposit(amount);
	}

}
