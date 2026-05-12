package ArraysSorting;

import java.util.Arrays;

public class Sortcolor75 {
    public static void main(String[] args) {
        int[] ra={0,1,2,2,1,0,0,0,1,1,2,1,2,1,0,0};
        Sortcolor(ra);
        System.out.println(Arrays.toString(ra));

    }
    public static void Sortcolor(int[] arr){
        int l=arr.length;
        int low=0;
        int mid=0;
        int high=l-1;
        while(high>=mid){
            if(arr[mid]==0){
                int temp=arr[mid];
                arr[mid]=arr[low];
                arr[low]=temp;
                low++;mid++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else if(arr[mid]==2){
                int temp=arr[mid];
                arr[mid]=arr[high];
                arr[high]=temp;
                high--;

            }
        }
    }
}
