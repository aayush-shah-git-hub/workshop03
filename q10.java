package week3workshop3;

class BankAccount10{
    private double balance;

    void setBalance(double b){
        balance=b;
    }

    double getBalance(){
        return balance;
    }
}

public class q10 {
    public static void main(String[] args) {

        BankAccount10 b=new BankAccount10();
        b.setBalance(5000);

        System.out.println("Balance = "+b.getBalance());
    }
}