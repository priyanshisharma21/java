package hashing;
import java.util.*;

public class NumberHash {
    public static void main(String[]args){
        int[]arr={1,2,1,3,2};
        int[]hash=new int[13];
        for(int i=0;i<arr.length;i++){
            hash[arr[i]]+=1;
        }
        int n=5;
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<n;i++){
            System.out.println("enter number");
            int num=sc.nextInt();
            System.out.println(num +" appears "+hash[num]+" times");
        }
    }
}
