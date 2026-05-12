package Recursion;

import java.util.Arrays;

public class sumtriangle {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5};
        triangle(a);
    }
    public static void triangle(int[] arr){

        if(arr.length<1){
            return;
        }
        int[] newarr=new int[arr.length-1];
        for(int i=0;i< newarr.length;i++){
            newarr[i]=arr[i]+arr[i+1];

        }
        System.out.println(Arrays.toString(arr));
        triangle(newarr);

    }
}
