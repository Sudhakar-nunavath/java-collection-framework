package listexample;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {


    public static void main(String[]args){

        // LinkedList Internally uses arraylist.

        List<Integer> li=new LinkedList<>();


        li.add(10);
        li.add(20);
        li.add(30);
        li.add(40);
        li.add(20);
        li.add(60);
        li.add(80);
        // li.add(null);
        System.out.println("Printing List :  "+li);

        // to remove value we need to specify the index which ele we want to remove

        li.remove(6);
        li.remove(0);
        System.out.println("Printing after removing 0,6 index : "+li);


        // size

        System.out.println("printing the size : "+li.size());

        // printing in ascending order and descending order

        Collections.sort(li);
        System.out.println("printing ascending :"+li);

        // descending
        Collections.sort(li,Collections.reverseOrder());
        System.out.println("printing descending order :"+li);

        // traverse using for each

        for(Integer ele:li){
            System.out.println(ele);
        }



    }
}
