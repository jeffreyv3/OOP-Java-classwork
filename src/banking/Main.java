
package banking;

public class Main {

    public static void main(String[] args) {

        
        BankAccount account1 = new BankAccount(
            "ACC001", "John Kamau", "Savings", 5000
        );

        BankAccount account2 = new BankAccount(
            "ACC002", "Mary Wanjiku", "Current", 10000
        );

        
        BankAccount account3 = new BankAccount();

        
        System.out.println("FIRST ACCOUNT");
        account1.displayAccountDetails();

        System.out.println("\nSECOND ACCOUNT");
        account2.displayAccountDetails();

        System.out.println("\nTHIRD ACCOUNT");
        account3.displayAccountDetails();

        
        System.out.println("\nGETTER DEMONSTRATION");
        System.out.println("Account holder: " + account1.getAccountHolder());
        System.out.println("Balance: " + account1.getBalance());

        
        account1.setAccountHolder("John Mwangi");
        account1.setAccountType("Current");

        
        System.out.println("\nDEPOSIT TEST");
        account1.deposit(2000);

        
        System.out.println("\nWITHDRAWAL TEST");
        account1.withdraw(1000);

        
        System.out.println("\nINVALID TRANSACTION TESTS");
        account1.deposit(-500);
        account1.withdraw(50000);
        account1.withdraw(-200);

        
        System.out.println("\nDUPLICATE ACCOUNT TEST");

        try {
            BankAccount account4 = new BankAccount(
                "ACC001", "Peter Otieno", "Savings", 3000
            );
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        
        System.out.println("\nUPDATED ACCOUNT DETAILS");
        account1.displayAccountDetails();
    }
}
