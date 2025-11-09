//static in this means: Static methods of a class can we called without creating the object of that class, 
//If we do not use the static keyword in the main function, then first we need to create the object of class Static,
//But for that the code exection must start, code execution starts from the main, but main needs an object to run, this deadlock problem arrives.
//So we use static keyword in the main.

class Calculator{

    int x = 6; // Instance variable, creates unique for each object with seperate memory.
    static int y; //static variable, common across all the objects, if one object changes this, it reflects on all the objects.

    public static int add(int n1, int n2){
        // System.out.println("Inside static method "+ x); // Error: non-static variable x cannot be referenced from a static context
        // We cannot use the insatance varibles(non static varibles) inside the static method, we can only use the static vaibles
        System.out.println("Inside the static method, value of static variable is "+y);
        return n1+n2;
    }

    //So how to use instance variables inside the static methods: by passing the object reference.
    public static void statPrint(Calculator c){
        System.out.println("Inside the static method, value of instance vairble is " + c.x);
    }

    public void print(){
        System.out.println("Inside a non-static method "+ x); //we can use instance vaiables inside the non static methods.
    }

    // we can initialize the instance variables when object is created using the constructor,
    // but how to initialize the static variable? we cannont init it in the constructor(we can but dont make sense as it must be init only once)
    // for this we have static block to initialize the static variable.
    // Static block is called only once, irrespective of how many objects you create. can prove this using print statements
    // Staic block is called first before any constructor.
    static {
         y=10;
    }
}
public class Static {
    public static void main(String s[]){ 
        int ans = Calculator.add(5,7); // can call a class static function without creating an object.
        System.out.println("Answer: "+ ans);
        
        // Calculator.print(); Error: Cannot make a static reference to the non-static method print() from the type Calculator
        // We need to create the object first to call the non static menthods.

        Calculator obj = new Calculator();
        obj.print();

        Calculator.statPrint(obj);

        //Static block is called only when class is loaded, class is loaded only when we create any object,
        //If we want to load a class without creating the object then:
        // Class.forName("Calculator"); // this loads the class without creating any of the object. (Class loader is called)
    }
}
