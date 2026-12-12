
package module_01_oopfundamentals;

public class Account {

    // field
    String accountNumber;
    Customer accountHolder;
    String accountType;
    double balance;

    // constructor
    Account() {
        this("SB00", new Customer(), "Savings", 0.0);
    }

    Account(String accountNumber) {
        this(accountNumber, new Customer(), "Savings", 0.0);
    }

    Account(String accountNumber, Customer accountHolder) {
        this(accountNumber, accountHolder, "Savings", 0.0);
    }

    Account(String accountNumber, Customer accountHolder, String accountType) {
        this(accountNumber, accountHolder, accountType, 0.0);
    }

    Account(String accountNumber, Customer accountHolder, String accountType, double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;

        if (accountHolder == null) {
            System.out.println("Invalid Customer");
            this.balance = 0.0;
        }
        else if (!Double.isFinite(balance) || balance < 0) {
            System.out.println("Invalid Initial Balance");
            this.balance = 0.0;
        }
        else {
            this.balance = balance;
        }
    }

    // behaviour

    public void displayAccountDetails() {
        System.out.println("\n Account Number :" + accountNumber);
        System.out.println("Account Holder name :" + accountHolder.customerName);
        System.out.println("Account Type :" + accountType);
        System.out.println("Available Balance :" + balance + "\n");
    }

    public void deposit(double money) {

        if (!Double.isFinite(money) || money <= 0) {
            System.out.println("\nEnter Valid Amount");
        }
        else {
            balance = balance + money;
            System.out.println("\nDeposited Money Was Credited");
        }
    }

    public void withdraw(double money) {

        if (!Double.isFinite(money) || money <= 0) {
            System.out.println("\nEnter Valid Amount");
        }
        else if (money > balance) {
            System.out.println("\nYou Dont Have Sufficent Balance");
        }
        else {
            balance = balance - money;
            System.out.println("\nWithdraw Money Was Debited");
        }
    }

    public void checkBalance() {
        System.out.println(accountNumber + " Balance Are " + balance);
    }
}
