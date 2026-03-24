package week3workshop3;

class Address11{
    private String city;

    void setCity(String c){
        city=c;
    }

    String getCity(){
        return city;
    }
}

public class q11 {
    public static void main(String[] args) {

        Address11 a=new Address11();
        a.setCity("Kathmandu");

        System.out.println(a.getCity());
    }
}
