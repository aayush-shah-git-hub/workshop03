package week3workshop3;

class BankAccount7{
    int acc;
    double bal;

    BankAccount7(int a,double b){
        acc=a;
        bal=b;
    }
}

public class q7 {
    public static void main(String[] args) {

        BankAccount7 b=new BankAccount7(101,5000);
        System.out.println(b.acc+" "+b.bal);
    }
}