//instance member variavble.non static,object member varable
class Mahesh{
    int x;  //instance member variable ,object member variable
    int y;
    void func(){       //instance member function
        System.out.println("finge");

    }
    void func1(){
        System.out.println("cringie");

    }
}
class Object1 {
    public static void main(String []args){
       // System.out.println("gigantic");
        Mahesh m1=new Mahesh();
       // m1.func1();
        m1.x=5;
        m1=new Mahesh();
        

    }

    
}
