class A {
    public void show(){
        System.out.println("In A Show");
    }
    public void funA(){
        System.out.println("Function in A");
    }
}

class B extends A {
    public void show(){
        System.out.println("In B Show");
    }

    public void funB(){
        System.out.println("Function in B");
    }
}

class C extends A {
    public void show(){
        System.out.println("In C Show");
    }

    public void funC(){
        System.out.println("Function in C");
    }
}

public class Poly {
    public static void main(String s[]){
        A obj = new A();
        obj.show();

        obj = new B(); // object of derived class can be assigned to reference of base class, only allowed in inheritance
        obj.show();
        // obj.funB(); // This cannont be done as the refernce is of type base class so, the functions common in the base class can only be called.
        // Error: The method funB() is undefined for the type AJava

        obj = new C();
        obj.show();
        // obj.funC(); similarly with this too...
        //we can call any base class function with this.
        obj.funA();

        C cobj = new C();
        cobj.show();
        cobj.funA();
        cobj.funC();

        // This is an example for run time polymorphisim, called as Dynamic Method Dispatch

        // obj = new C(); so how do we call funC when the object is created from the refernce of base class, we can use donwcasting.
        C obj1 = (C) obj;
        obj1.funC();
    }
}
