package Hashing;

import java.util.Scanner;

public class Alphabets {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String alpha=sc.nextLine();
        int[] hashh=new int[26];
        for(int i=0;i<alpha.length();i++){
            hashh[alpha.charAt(i)-'a']++;
        }


            char c=sc.next().charAt(0);
            System.out.println(hashh[c-'a']);

    }
}
