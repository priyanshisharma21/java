package hashing;

import java.util.Scanner;

public class CharacterHash {
    public static void main(String[]args){
        String s="asnveofb";
        int[]hash=new int [26];
        for(int i=0;i<s.length();i++){
            hash[s.charAt(i)-'a']+=1;
        }
        System.out.println("Count characters");
        int n=5;
        Scanner sc =new Scanner(System.in);
        while(n>0){
            char ch=sc.next().charAt(0);
            System.out.println(ch+" appears"+ hash[ch-'a']+ " times");
            n--;
        }
    
    }
}
