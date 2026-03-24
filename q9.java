package week3workshop3;

class Box9{
    int l,b,h;

    Box9(){ l=10; b=8; h=12; }

    Box9(int x){ l=b=h=x; }

    Box9(int x,int y,int z){
        l=x;
        b=y;
        h=z;
    }

    void volume(){
        System.out.println("Volume = "+(l*b*h));
    }
}

public class q9 {
    public static void main(String[] args) {

        new Box9().volume();
        new Box9(5).volume();
        new Box9(5,4,3).volume();
    }
}