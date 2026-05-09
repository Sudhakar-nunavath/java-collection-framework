package setexample;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[]args) {


        Set<String> set = new TreeSet<>();

        set.add("Guave");
        set.add("mango");

        set.add("Banana");
        set.add("Apple");
        System.out.println("Printing set :" + set);

        //to remove specify the ele which u want to remove

        set.remove("Guava");
        System.out.println("printing after ele remove: " + set);

        for (String word : set) {
            System.out.println(word);
        }
    }
}