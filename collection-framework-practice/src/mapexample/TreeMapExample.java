package mapexample;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {

    public static void main(String[]args){

        Map<Integer,String> map=new TreeMap<>();

        map.put(101,"Mango");
        map.put(102,"Guava");
        map.put(103,"banana");
        map.put(104,"grapes");
        map.put(107,"Mango");
        map.put(101,"Orange");
        System.out.println("printing hashmap : "+map);

        //remove


        System.out.println("After Remove operation  "+map);



    }
}
