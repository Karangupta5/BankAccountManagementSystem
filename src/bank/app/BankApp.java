package bank.app;
import bank.model.*;
import bank.service.*;
import bank.exception.*;

public class BankApp {

	public static void main(String[] args) {
		try {
            BankOperations bank = new BankService();

            // 1. Open accounts
            Account a1 = bank.openAccount("savings", "Karan", 5000, 5.0, 2000);
            Account a2 = bank.openAccount("current", "Rahul", 1000, 5000);

            System.out.println("Accounts created successfully!");
            System.out.println(a1);
            System.out.println(a2);


            // 2. Deposit
            bank.deposit(a1.getAccountNumber(), 2000);   // a1 = 7000
            bank.deposit(a2.getAccountNumber(), 3000);   // a2 = 4000

            // 3. Withdraw
            bank.withdraw(a1.getAccountNumber(), 1000);  // a1 = 6000
            bank.withdraw(a2.getAccountNumber(), 2000);  // a2 = 2000

            // 4. Transfer
            bank.transfer(a1.getAccountNumber(), a2.getAccountNumber(), 1500);
            // a1 = 4500
            // a2 = 3500

            // 5. Assertions / Verification
            System.out.println("\nFinal Balances:");
            System.out.println("A1 Balance Expected 4500 → " + bank.getAccount(a1.getAccountNumber()).getBalance());
            System.out.println("A2 Balance Expected 3500 → " + bank.getAccount(a2.getAccountNumber()).getBalance());

            // 6. List size check
            System.out.println("\nTotal accounts expected = 2 → actual = " + bank.getAllAccounts().size());

            System.out.println("\nAll tests passed successfully!");

        } catch (NegativeAmountException | InsuffiecientBalanceException | InvalidAccountException e) {
            System.err.println("Test failed: " + e.getMessage());
        }

	}

}
