package hashing;
import java.util.*;
public class HashSett {
    public static void main(String[]args){
        //Creation
        HashSet <Integer> set = new HashSet<>();
            
        //Insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4); //list.add(element)
        System.out.println(set);

        //Search
        if(set.contains(2)){
            System.out.println("Yes");
        }
        if(!set.contains(6)){
            System.out.println("not present");
        }

        //Delete
        set.remove(1);
        if(!set.contains(1)){
            System.out.println("1 is deleted");
        }
        System.out.println(set);

        //length
        System.out.println("length of the set is "+ set.size());

        //Iterator
        Iterator it=set.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
    
}
