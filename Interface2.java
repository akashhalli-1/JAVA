interface A {
    void walk();
}
interface B{
    void run();
}
//To inherit the interface, we use the keyword extends
interface Z extends A{
    //valid
}
class C implements Z,B{ // a class can implement more than 1 interface and it should implement all the methods from all interfaces which it extends
    public void walk(){
        System.out.println("Walking...");
    }
    public void run(){
        System.out.println("Running...");
    }
}

public class Interface2 {
    public static void main(String s[]){
        C obj = new C();
        obj.walk();
        obj.run();
    }
}

// class -> class : extends
// class -> interface : implements
// interface -> interface : extends