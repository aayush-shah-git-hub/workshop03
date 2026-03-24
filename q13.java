package week3workshop3;

class BankAccount13{

    BankAccount13(){
        System.out.println("Default constructor");
    }

    BankAccount13(int a){
        System.out.println("Account: "+a);
    }

    BankAccount13(int a,double b){
        System.out.println(a+" "+b);
    }
}

public class q13 {
    public static void main(String[] args) {

        new BankAccount13();
        new BankAccount13(101);
        new BankAccount13(101,5000);
    }
}