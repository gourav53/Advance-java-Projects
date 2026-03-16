public class Mainclass {

    public static void main(String[] args) {

        HDFCAccount acc = new HDFCAccount();

        try {

            acc.deposit(5000);
            acc.withdraw(2000);
            acc.currentBalance();

        }
        catch(InvalidAmountException e) {
            System.out.println(e.getMessage());
        }
        catch(InsufficientAmountException e) {
            System.out.println(e.getMessage());
        }

    }
}