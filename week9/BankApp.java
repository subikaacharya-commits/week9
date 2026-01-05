package week9;


/**
 * Write a description of class aa here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp {
    public static void main(String[] args) {
        SavingAccount sa = new SavingAccount(101, "Subika", 10000, 5);
        sa.deposit(2000);
        System.out.println("Saving Account Balance: " + sa.getBalance());
        System.out.println("Interest: " + sa.calculateInterest());
        CurrentAccount ca = new CurrentAccount(201, "Applepie", 5000, 3000);
        ca.deposit(1000);

        if (ca.withdraw(8000)) {
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal failed");
        }

        System.out.println("Current Account Balance: " + ca.getBalance());
    }
}
