package Pattrens;

import java.util.Scanner;

public class p18 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            int ch=65 +n-1;
            ch=ch-i;
            for(int j=0;j<=i;j++){
                System.out.print((char)(ch));
                ch++;
            }
            System.out.println();


        }
    }
}
