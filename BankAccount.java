public class BankAccount {
    private String owner;
    private int balance;

    public BankAccount(String owner) {
        this.owner = owner;
        balance = 0;
    }
    public BankAccount(String owner, int balance) {
        this.owner = owner;
        this.balance = balance;
    }
    public void deposit(int amount) {
        balance += amount;
        System.out.println("Hisobingizga " + amount + " so‘m tushdi. \n" +
                "Hisobingizda " + balance + " so'm mavjud.");
    }
    public void withdraw(int amount) {
        if (balance < amount) {
            System.out.println("Hisobingizda yetarli mablag' mavjud emas.");
        } else {
            balance -= amount;
            System.out.println("Operatsiya muvaffaqiyatli yakunlandi. Pulni oling." +
                    " \nKarta hisobidagi qoldiq': " + balance + " so'm");
        }
    }
    public void showBalance() {
        System.out.println("Hozirda balansingizda " + balance + " so'm mavjud");
    }
}
