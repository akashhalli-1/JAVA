public class Finally {
    public static void main(String s[]){
        int i=0;
        int j=0;
        try{
            j = 18/i;
        } catch (ArithmeticException e){
            System.out.println("Something Went Wrong!");
        } finally { //Executes always irrespetive of exception or not
            System.out.println("Bye...!");
        }
        //finally can be used without using catch block.
        System.out.println("J: " + j);
    }
}
