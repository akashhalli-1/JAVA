//If an interface has only 1 method, then we call it as Functional Interface or SAP
@FunctionalInterface
interface A{
    void show();
    // void run(); // we can create many functions in this interface, but if we want to restrict it to functional Interface and should have only 1 method, we use anotation.
    //If we use the annotation , we get the error if we create 2 or more methods
}

public class Interface3 {
    public static void main(String s[]){
        A obj = new A(){
            public void show(){
                System.out.println("In Anonymous Show...");
            }
        };
        obj.show();
    }
}

/*
 
A obj = [ new A(){
            public void show] () {   -> We know what we are trying to do, (creating the anonnymous object using interface), 
                                        What if we tell the to fill the part of code mentioned in []...
                                        this is called lambda expressions
                System.out.println("In Anonymous Show...");
            }
        };

        next file... Lambda.java

 */