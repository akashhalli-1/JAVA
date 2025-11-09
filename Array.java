public class Array {
    public static void main(String s[]){
        int arr[][] = new int[3][]; //jagged array -> we must mention how many arrays are there, but we have have different number of elements inside each of them.

        // 2 0 9 
        // 1 8 5 7 
        // 8 3 
        arr[0] = new int[3]; 
        arr[1] = new int[4];
        arr[2] = new int[2];

        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                arr[i][j] = (int)(Math.random()*10);
            }
        }

        //enhanced for loop
        for(int n[]: arr){
            for(int m: n){
                System.out.print(m + " ");
            }
            System.out.println();
        }

    }
}
