package ArraysSorting;

public class LongestSubarray {
    public static void main(String[] args) {
        int[] arr={1,2,3,1,1,1,1,4,2,3};
        System.out.println(subarray(arr,5));
    }
    public static int subarray(int[] arr,int m){
        int n=arr.length;
        int max=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum=sum+arr[k];
                    if(sum==m &&(k-i+1)>max){
                        max=k-i+1;
                    }
                }
            }
        }
        return max;
    }
}
