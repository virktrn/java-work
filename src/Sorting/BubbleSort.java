package Sorting;

import java.util.Arrays;

public class BubbleSort {
    //push the max to the last by adjacent swap
    public static void main(String[] args) {
        int[] arr={13,46,55,24,9};
        int n=arr.length;
        for(int i=n-1;i>=0;i--){
            for(int j=0;j<i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
