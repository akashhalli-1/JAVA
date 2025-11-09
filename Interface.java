interface A {
    //when you declare the interface, by default all the mentods are: 'public abstract'

    void show();  //same as: public abstract void show();
    void drive();

    //interface can also have variables...
    // By default the variables are 'final(constant) and static'
    // int age; //error
    int age = 21;
    String area = "angol";
}
//implements: keyword used to use class as interface...
//If you dont implement the methods as in the interface, then the class becomes abstract

class B implements A{   //class B implements abstract A
    public void show(){
        System.out.println("In Show...");
    }
    public void drive(){
        System.out.println("In Drive method...");
    }
}
public class Interface {
    public static void main(String s[]){
        // A obj = new A();     -> you cannot create the object of the interfaces
        B obj = new B();
        obj.show();
        obj.drive();

        //As the variables are static, we can use them without instantiating an object
        System.out.println("Area is "+ A.area);
        // A.age = 22; -> cannot be done, as the variables are final
    }
}
