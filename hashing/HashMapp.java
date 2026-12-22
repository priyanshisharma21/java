package hashing;
import java.util.*;

public class HashMapp{
    public static void main(String[]args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("India",150);
        map.put("China",120);
        map.put("US",60);
        System.out.println(map);
        //update china value
        map.put("China",140);
        System.out.println(map);
        //SEARCH
        if(map.containsKey("India")){
            System.out.println("Key is Present");
        }
        else{
            System.out.println("Key is not present");
        }
        //to get value
        System.out.println(map.get("China"));

    }
}
