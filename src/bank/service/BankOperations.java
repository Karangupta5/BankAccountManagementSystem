package bank.service;
import bank.model.*;
import bank.exception.*;
import java.util.*;

public interface BankOperations {

	Account openAccount(String type,String name,double openingBalance,double... extraParams) throws NegativeAmountException;
	void closeAccount(long accountNumber) throws InvalidAccountException;
	Account getAccount(long accountNumber) throws InvalidAccountException;
	List<Account> getAllAccounts();
	void deposit(long accountNumber, double amount) throws InvalidAccountException, NegativeAmountException;
	void withdraw(long accountNumber, double amount) throws InvalidAccountException, NegativeAmountException, InsuffiecientBalanceException;
	void transfer(long fromAcc, long toAcc, double amount) throws InvalidAccountException, NegativeAmountException, InsuffiecientBalanceException;
}
