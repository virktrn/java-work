package Pattrens;

import java.util.Scanner;

public class p20 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=2*n-1;i++){
            if(i>5){

                for(int j=1;j<=i-2*(i-n);j++){
                    System.out.print("*");
                }
                for(int j=1;j<=2*(i-n);j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=i-2*(i-n);j++){
                    System.out.print("*");

                }


                System.out.println();

            }
            else{
                for(int j=1;j<=i;j++){
                    System.out.print("*");
                }
                for(int j=1;j<=2*n-2*i;j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=i;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
