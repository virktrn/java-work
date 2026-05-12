package Pattrens;

import java.util.Scanner;

public class p15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int t=65;
        for(int i=0;i<n;i++){
            for(int j=65;j<t+(n-i);j++){
                System.out.print((char) j);
            }
            System.out.println();
        }
    }
}
