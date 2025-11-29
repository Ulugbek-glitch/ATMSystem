import java.util.Scanner;

public class ATMSystem {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        BankAccount account = new BankAccount("Hikmatillo", 1780000);

        while (true) {
            System.out.println("----Quyidagi menulardan birini tanlang----");
            System.out.println("1.Hisobni to'ldirish.");
            System.out.println("2.Naqd pul yechish.");
            System.out.println("3.Balansni ko'rish.");
            System.out.println("4.Amaliyotni yakunlash.");
            System.out.print("Menuni kiriting: ");

            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Summani kiriting:");
                    int depositAmount = scan.nextInt();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.println("Summani kiriting:");
                    int withdrawAmount = scan.nextInt();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.showBalance();
                    break;
                case 4:
                    System.out.println("Amaliyotni yakunlayman.");
                    scan.close();
                    return;

                default:
                    System.out.println("Operatsiyani bajarib bo'lmaydi. Iltimos qaytadan urinib ko'ring.");
            }
        }
    }
}
