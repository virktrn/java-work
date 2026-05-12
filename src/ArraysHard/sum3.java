package ArraysHard;


import java.util.*;

public class sum3 {
    public static List<List<Integer>> sum(int[] arr){
        Set<List<Integer>>hsh=new HashSet<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            Set<Integer>row=new HashSet<>();
            for(int j=i+1;j<n;j++){
                int third=-(arr[i]+arr[j]);
                if(row.contains(third)){
                    List<Integer> temp=Arrays.asList(arr[i],arr[j],third);
                    temp.sort(null);
                    hsh.add(temp);
                }
                row.add(arr[j]);
            }
        }
        List<List<Integer>> ans=new ArrayList<>(hsh);
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = { -1, 0, 1, 2, -1, -4};
        List<List<Integer>> ans = sum(arr);
        for (List<Integer> it : ans) {
            System.out.print("[");
            for (Integer i : it) {
                System.out.print(i + " ");
            }
            System.out.print("] ");
        }
        System.out.println();

    }
}
