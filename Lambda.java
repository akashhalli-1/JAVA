//IMP:::::: Lambda Expressions work only work with functions interface
@FunctionalInterface
interface A{
    void show();
}

@FunctionalInterface
interface B{
    void printI(int i);
}

@FunctionalInterface
interface C{
    int add(int a, int b);
}

public class Lambda {
    public static void main(String s[]){
        // A obj = new A() {
        //     public void show(){
        //         System.out.println("In anonymous show...");
        //     }
        // };

    //    A obj = () -> {
    //         System.out.println("In Lambda Show...");
    //     };

        // If we have only 1 statement in the method then...
  //      A obj1 = () -> System.out.println("In Lamda Show 2...");
        // obj1.show();

        // B objB = (int i) -> System.out.println("Value of i: " + i);
        // B objB = (i) -> System.out.println("Value of i: " + i);
        // B objB = i -> System.out.println("Value of i: " + i);   // All 3 are valid

        // objB.printI(6);

        // C objC = new C(){
        //     public int add(int a, int b){
        //         return a+b;
        //     }
        // };
        // Above code can be written using lamda functions as:
         
        C objC = (i, j) -> i+j;

        int result = objC.add(3,4);
        System.out.println(result);
    }
}
