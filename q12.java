package week3workshop3;

class Customer12{
    private int id;
    private String name;

    Customer12(int i,String n){
        id=i;
        name=n;
    }

    int getId(){
        return id;
    }
}

public class q12 {
    public static void main(String[] args) {

        Customer12 c=new Customer12(1,"Ayush");
        System.out.println("Customer ID: "+c.getId());
    }
}