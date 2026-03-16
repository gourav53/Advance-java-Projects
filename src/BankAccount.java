public interface BankAccount {

     void deposit(double amount)
             throws InvalidAmountException;

     void withdraw(double amount)
             throws InvalidAmountException, InsufficientAmountException;

     void currentBalance();

     void transferMoney(BankAccount destAcc, double amount)
             throws InsufficientAmountException, InvalidAmountException;
}