package week9;


/**
 * Write a description of class SavingAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class SavingAccount extends BankAccount {
    double interestRate;

    SavingAccount(int accountNumber, String accountHolderName, double balance, double interestRate) {
        super(accountNumber, accountHolderName, balance);
        this.interestRate = interestRate;
    }

    double calculateInterest() {
        return super.getBalance() * interestRate / 100;
    }
}
