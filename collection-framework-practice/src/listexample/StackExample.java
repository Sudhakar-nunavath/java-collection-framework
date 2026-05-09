package listexample;

import java.util.Stack;

public class StackExample {

    public static void main(String[]args){


        Stack<String>st=new Stack<>();

        //for adding ele in stack (push)

        st.push("mango");
        st.push("Banana");
        st.push("Apple");
        st.push("Grapes");
        st.push("Pine Apple");
        st.push("guava");

        System.out.println("printing ele stack :"+st);

        //remove ele from top (pop)

        st.pop();
        System.out.println("Printing stack remove top ele :"+st);


        //traverse

        for(String fruits:st){
            System.out.println(fruits);
        }

    }
}
