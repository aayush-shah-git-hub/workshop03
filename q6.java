package week3workshop3;

class Lamp6{
    boolean isOn;

    void turnOn(){
        isOn=true;
        System.out.println("Lamp ON");
    }

    void turnOff(){
        isOn=false;
        System.out.println("Lamp OFF");
    }
}

public class q6 {
    public static void main(String[] args) {

        Lamp6 l=new Lamp6();
        l.turnOn();
        l.turnOff();
    }
}
