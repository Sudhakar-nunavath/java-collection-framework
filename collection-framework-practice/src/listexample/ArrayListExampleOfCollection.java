package listexample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListExampleOfCollection {

    public static void main(String[]args){

        // null values can be added
        /* int a=null; it cannot be assigned
          Integer k=new Integer(null) Using Wrapper class we can assign null value
         */


        // list can have duplicate values
        List<Integer>li=new ArrayList<>();

        //add operation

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
