
abstract class Car {
    //only abstract class can have abstract methods,
    public abstract void drive();

    //abstract class can have non abstract methods as well...
    public void show(){
        System.out.println("Abstract class ka method");
    }
}
/*
 
class Tata extends Car{ //class which inherits the abstract class should provide the implementation for the abstract methods
    //If you dont override the abstract method, then this gives an error
    public void drive(){
        System.out.println("Driving Tata car...");
    }
    //If you dont want to provide the implementation here, then you can make this class also an abstract
}

*/
public class Abstract {
    public static void main(String s[]){
        //can create the object using abstract class ka reference, but cannot create the object of the abstract class***
        // Car obj = new Tata();
        // obj.show();
        // obj.drive();

        //Using the concept of both abstract class and anonymous class:
        //Override the abstract method in anonymous class:
        Car obj = new Car(){
            public void drive(){
                System.out.println("Driving Anonymous Class Car...");
            }
        };
        obj.show();
        obj.drive();
    }
}
