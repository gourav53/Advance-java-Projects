public class HDFCAccount implements BankAccount {

    private double balance;

    public void deposit(double amount) throws InvalidAmountException {

        if(amount <= 0)
            throw new InvalidAmountException("Invalid deposit amount");

        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount)
            throws InvalidAmountException, InsufficientAmountException {

        if(amount <= 0)
            throw new InvalidAmountException("Invalid withdrawal amount");

        if(amount > balance)
            throw new InsufficientAmountException("Not enough balance");

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    public void currentBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void transferMoney(BankAccount destAcc, double amount)
            throws InsufficientAmountException, InvalidAmountException {

        withdraw(amount);
        destAcc.deposit(amount);
    }
}