public class BankMain {
    public static void main(String[] args) {
        BankAccount x = new BankAccount("Hikmatillo");
        BankAccount y = new BankAccount("Hikmatillo", 2500000);

        x.deposit(400000);
        y.deposit(200000);
        y.withdraw(300000);
        y.showBalance();
    }
}
