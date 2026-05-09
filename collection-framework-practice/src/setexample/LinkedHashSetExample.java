package setexample;

import java.util.HashSet;
import java.util.Set;

public class LinkedHashSetExample {
    public static void main(String[]args){

        Set<String> set=new HashSet<>();
        //HashSet use set internally
        //in odered form of list

        set.add("Guave");
        set.add("mango");
        set.add(null);
        set.add("Banana");
        set.add("Apple");
        System.out.println("Printing set :"+set);

        //to remove specify the ele which u want to remove

        set.remove("Guava");
        System.out.println("printing after ele remove: "+set);

        for(String word:set){
            System.out.println(word);
        }


    }
}
