package mapexample;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {


    public static void main(String[]args){

        Map<Integer,String> map=new LinkedHashMap<>();

        map.put(101,"Mango");
        map.put(102,"Guava");
        map.put(103,"banana");
        map.put(104,"grapes");
        map.put(107,"Mango");
        map.put(101,"Orange");

        System.out.println("printing hashmap : "+map);

        //remove

        map.remove(null);
        System.out.println("After Remove operation  "+map);



    }
}
