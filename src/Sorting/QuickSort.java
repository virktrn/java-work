package Sorting;

import java.util.Arrays;

public class QuickSort {
//divide and conquer
    public static void main(String[] args) {
        int[] arr={32,11,5,6,32,43,54,90};
        quicksort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));


    }
    public static  void quicksort(int[] arr,int low,int high){
        if(low<high) {
            int pIndex = partition(arr,low,high);
            quicksort(arr,low,pIndex-1);
            quicksort(arr,pIndex+1,high);
        }
    }
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low;
        int k = high;
        while (i < k) {
            while (i <= high && arr[i] <= pivot) {
                i++;
            }
            while (k >= low && arr[k] > pivot) {
                k--;
            }
            if (i < k) {
                int temp = arr[i];
                arr[i] = arr[k];
                arr[k] = temp;
            }
        }
        // Place pivot at correct position
        int temp = arr[low];
        arr[low] = arr[k];
        arr[k] = temp;
        return k;
    }
}
