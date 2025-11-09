class A{
    public A(){
        System.out.println("In A default");
    }

    public A(int n){
        System.out.println("In A Para");
    }
}

// each inherited class has s special function : super() -> which calls its parent class.
//When the child constructor is called, the super() is called first. 
class B extends A{
    public B(){
        // super(); // calls the parent/super class ka default constrctor
        super(5); //calls the parent/super class ka parameter constructor
        System.out.println("In B default");
    }
    public B(int n){
        this(); // calls this class ka default constructor
        System.out.println("Int B Para");
    }
}

public class Inheritance2 {
    public static void main(String s[]){
        // B obj = new B(5);
    }
}
