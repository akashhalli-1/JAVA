class Calc {
    
    public int add(int n1, int n2){
        return n1+n2;
    }

    public int sub(int n1, int n2){
        return n1-n2;
    }
}
// for each class we create in main file, when compiled (if created object of this class) it create a seperate .class file for each of these classes

class AdvCalc extends Calc{
    public int multi(int n1, int n2){
        return n1*n2;
    }

    public int div(int n1, int n2){
        return n1/n2;
    }
}

// There is not multiple inheritance in java, (ie. we can not inherit from 2 or more classes)
class SciCalc extends AdvCalc { //multi level inheritance
    public int power(int n1, int n2){
        return (int)Math.pow(n1, n2);
    }
}

public class Inheritance {
    public static void main(String s[]){
        SciCalc c = new SciCalc();

        int r1 = c.add(4, 5);
        int r2 = c.sub(9, 2);
        int r3 = c.multi(6, 9);
        int r4 = c.div(45, 15);
        int r5 = c.power(3, 3);

        System.out.println(r1+" "+r2+" "+r3+" "+r4+" "+r5);
    }
}
