package Recursion;

import java.util.Arrays;

public class swap {
    public static void main(String[] args) {
    int[] arr={1,2,3,4,5};
    rev(0,arr,arr.length-1);
    System.out.println(Arrays.toString(arr));
    }
    public static void rev(int st,int[] arr,int end){
        if(st>=end){
            return;
        }
        int temp=arr[st];
        arr[st]=arr[end];
        arr[end]=temp;
        rev(st+1,arr,end-1);

    }
}
