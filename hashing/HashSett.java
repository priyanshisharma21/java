package hashing;
import java.util.*;
public class HashSett {
    public static void main(String[]args){
        //Creation
        // HashSet <Integer> set = new HashSet<>();
        HashSet <student> set = new HashSet<>();
        student s1=new  student(1,"priyanshi");
        student s2=new  student(1,"priyanshi");
        student s3=new  student(1,"priyanshi");
        student s4=new  student(1,"priyanshi");

        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);

        System.out.println(set);
        
            
        // //Insert
        // set.add(1);
        // set.add(2);
        // set.add(3);
        // set.add(4); //list.add(element)
        // System.out.println(set);

        // //Search
        // if(set.contains(2)){
        //     System.out.println("Yes");
        // }
        // if(!set.contains(6)){
        //     System.out.println("not present");
        // }

        // //Delete
        // set.remove(1);
        // if(!set.contains(1)){
        //     System.out.println("1 is deleted");
        // }
        // System.out.println(set);

        // //length
        // System.out.println("length of the set is "+ set.size());

        // //Iterator
        // Iterator it=set.iterator();
        // while(it.hasNext()){
        //     System.out.println(it.next());
        // }
    }
    
}
