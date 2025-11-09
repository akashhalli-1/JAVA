import java.util.ArrayList;
import java.util.Collection;
import java.util.List;


public class Arrays {
    public static void main(String s[]){
        //Collections do not support indexs, if we want to work with indices, then use List
        Collection<Integer> nums = new ArrayList<Integer>();
        nums.add(5);
        nums.add(8);
        nums.add(1);
        nums.add(6);

        for(int num : nums){
            System.out.println(num);
        }

        List<Integer> nums2 = new ArrayList<Integer>();
        nums2.add(3);
        nums2.add(4);
        nums2.add(5);
        nums2.add(6);
        System.out.println(nums2.get(2)); //get value at infex 2 -> 5
        for(int i=0; i<4; i++){
            System.out.println(nums2.get(i));
        }
    }
}
