
package banking;

import java.util.HashSet;
import java.util.Set;

public class BankAccount {

    
    private static Set<String> usedAccountNumbers = new HashSet<>();

    
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    public BankAccount() {
        this("DEFAULT001", "Default Holder", "Savings", 0.0);
    }

    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        String formattedNumber = accountNumber.trim().toUpperCase();

        if (usedAccountNumbers.contains(formattedNumber)) {
            throw new IllegalArgumentException("Account number already exists.");
        }

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }

        if (accountType == null ||
            (!accountType.equalsIgnoreCase("Savings") &&
             !accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Invalid account type.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }

        this.accountNumber = formattedNumber;
        this.accountHolder = accountHolder.trim();
        this.accountType = accountType;
        this.balance = balance;

        usedAccountNumbers.add(formattedNumber);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountHolder(String accountHolder) {

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }

        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {

        if (accountType == null ||
            (!accountType.equalsIgnoreCase("Savings") &&
             !accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException("Invalid account type.");
        }

        this.accountType = accountType;
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
        } else {
            balance += amount;
            System.out.println("Deposit successful.");
        }
    }

    
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    
    public void displayAccountDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }

}

