package week3workshop3;
import java.util.*;

class BankAccount {
    int acc;
    double bal;
    String name;
}

public class q4 {
    public static void main(String[] a) {

        Scanner s = new Scanner(System.in);
        BankAccount b = new BankAccount();

        System.out.print("Enter account number: ");
        b.acc = s.nextInt();

        System.out.print("Enter balance: ");
        b.bal = s.nextDouble();

        System.out.print("Enter name: ");
        b.name = s.next();

        System.out.println("Name: " + b.name);
        System.out.println("Balance: " + b.bal);

        s.close();
    }
}