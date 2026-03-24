package week3workshop3;

class BankAccount5{
    double bal=0;

    void deposit(double a){
        bal+=a;
        System.out.println("Balance: "+bal);
    }

    void withdraw(double a){
        bal-=a;
        System.out.println("Balance: "+bal);
    }
}

public class q5 {
    public static void main(String[] args) {

        BankAccount5 b=new BankAccount5();

        b.deposit(5000);
        b.withdraw(1000);
    }
}
