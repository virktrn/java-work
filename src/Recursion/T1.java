package Recursion;

public class T1 {
    public static void main(String[] args) {
    rec1(3,0);
    }
    public static void rec1(int i,int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }
        rec1(i-1,sum+i);
    }

}
