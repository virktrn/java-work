package Sorting;

public class SelectionSort {
    public static void main(String[] args) {
        //in selection sort we first select the min value and then we perform swapping
        int[] arr={13,46,55,24,9};
        int n=arr.length;
        for(int i=0;i<n-2;i++){

            for(int j=i+1;j<=n-1;j++){
                if(arr[j]<arr[i]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;

                }
            }
        }
        for(int k=0;k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
