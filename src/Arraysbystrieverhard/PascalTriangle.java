package Arraysbystrieverhard;

import java.util.ArrayList;
import java.util.List;

public class PascalTriangle {

    private static List<List<Integer>> ncr(int n){
        List<List<Integer>>triangle =new ArrayList<>();
        for(int i=0;i<n;i++) {
            List<Integer> row=new ArrayList<>();



            int res = 1;
            for (int j = 0; j <= i; j++) {
                row.add(res);
                res = res * (i- j);
                res = res / (j + 1);

            }
            triangle.add(row);
        }
        return triangle;
    }

    public static void main(String[] args) {

            System.out.println(ncr(5));

    }
}
