class Area{
    static void fun1(){
        System.out.println("D");
        
    }
    static void fun2(){
        System.out.println("W");
        
    }
}
class Example{
     static void fun1(){
     System.out.println("A");

    }
    static void fun2(){
         System.out.println("B");

    }
    public static void main(String []args){
        // System.out.println("cprint c");
         Example.fun1();
         Area.fun1();
         

    }
}