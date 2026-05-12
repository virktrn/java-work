package Sorting;

public class MergeSort {
    //divide and merge concept
    public static void main(String[] args) {
        int[] arr = {3, 7, 6, -10, 15, 23, 55, -13};
        mergesort(arr, 0, arr.length - 1);
        System.out.print("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

    }
    public static void mergesort(int[] arr,int left,int right){
        if(left<right){
            int mid=(left+right)/2;
            mergesort(arr,left,mid);

            mergesort(arr,mid+1,right);

            merge(arr,left,mid,right);
        }
    }
    public static void merge(int[] arr,int left,int mid, int right){
        int n1=mid-left+1;
        int n2=right-mid;

        int[] leftarr=new int[n1];
        int[] rightarr=new int[n2];

        for(int i=0;i<n1;i++){
            leftarr[i]=arr[left+i];
        }
        for(int i=0;i<n2;i++){
            rightarr[i]=arr[mid+1+i];
        }
        int i=0,j=0,k=left;


        while(i<n1 && j<n2){
            if (leftarr[i] <= rightarr[j]) {
                arr[k] = leftarr[i];
                i++;
            } else {
                arr[k] = rightarr[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements
        while (i < n1) {
            arr[k] = leftarr[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = rightarr[j];
            j++;
            k++;
        }
    }
}
// merge sort is the fastest technique to sort an array and it uses only n*log2n time complexity and for space complexity the worst case is during the merge because it need to create new temp array at every step so space complexity is O(n)....

