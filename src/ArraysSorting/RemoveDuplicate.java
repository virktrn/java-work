package ArraysSorting;

import java.util.Arrays;

public class RemoveDuplicate {
    public static void main(String[] arg){
        int[] arr={0,0,1,1,1,2,2,3,3,4};
        int n=((removeDuplicates(arr)));
        System.out.println(n);
//        System.out.println(Arrays.toString(arr));
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+",");
        }
    }
    public static int removeDuplicates(int[] nums) {
        int j = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[j] != nums[i]) {
                nums[++j] = nums[i];

            }
        }
        return ++j;
    }
}
