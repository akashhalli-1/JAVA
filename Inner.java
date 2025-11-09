class A {
    public int num = 8;

    public void show(){
        System.out.println("In show...");
    }

    class B{
        public void innerShow(){
            System.out.println("In Inner Show...");
        }
    }
    //Static can be used only to inner class
    static class C{
        public void innerShow(){
            System.out.println("In Inner show of static class...");
        }
    }
}

public class Inner {
    public static void main(String s[]){
        //To create the object of the inner class, we need to have the object of outer class first.
        A obj = new A();
        obj.show();

        //Creating the object of inner class
        //Creates a class file like A$B.class
        A.B obj1 = obj.new B();
        obj1.innerShow();

        //If the class is static, then the syntax to create the inner class object is:
        A.C obj2 = new A.C(); //Creates a class file like A$C.class
        obj2.innerShow();

        //Creating an anonymous class
        // Overriding the function show()
        A obj3 = new A(){       //Creates a class file like Inner$1.class
            public void show(){
                System.out.println("In Anonymous class ka show...");
            }        
        };

        //VERY IMPORTANT CONCEPT
        //Syntax:
        // className <objName> = new className(){  [can have anonymous class ka implementations here]   };
        obj3.show();
    }
}
