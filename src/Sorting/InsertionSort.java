package Sorting;

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        //take an element and place it in the correct place
        int[] arr={13,46,55,24,9};
        int n=arr.length;
        for(int i=1;i<n;i++){
            int j=i;
            while(j>0 && arr[j-1]>arr[j]){
                int temp=arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
