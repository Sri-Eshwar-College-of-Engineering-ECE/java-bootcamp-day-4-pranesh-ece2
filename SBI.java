import java.util.Scanner;

public class SBI{

    private long accountNumber;
    private double balance;

    static String bankName = "SBI";

    SBI(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void display() {
        System.out.println("Bank Name : " + bankName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance : " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Account Number 1:");
        long acc1 = sc.nextLong();

        System.out.println("Enter Balance 1:");
        double bal1 = sc.nextDouble();

        SBI b1 = new SBI(acc1, bal1);

        System.out.println("Enter Account Number 2:");
        long acc2 = sc.nextLong();

        System.out.println("Enter Balance 2:");
        double bal2 = sc.nextDouble();

       SBI b2 = new SBI(acc2, bal2);

        b1.display();
        System.out.println();

        b2.display();

        sc.close();
    }
}