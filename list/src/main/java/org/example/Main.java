package org.example;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
   //Array list
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(6);
  arrayList.remove(2);
        System.out.println(arrayList);


        //Linked list
        LinkedList<String> list = new LinkedList<>();

        // Add elements
        list.add("Apple");
        list.add("Orange");
        list.addFirst("Banana");  // Add to start
        list.add(1, "asfdfg");
        list.addLast("asfdhjhgfg");
        System.out.println("List: " + list);

        // Remove element
        list.remove("Orange");
        System.out.println("After remove: " + list);

        // Traverse
        for(String fruit : list) {
            System.out.println(fruit);
        }

            //HashSet
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("Apple");
        hashSet.add("Orange");
        hashSet.add("Banana");
        hashSet.add("Banana");
        hashSet.add("Banana");
        hashSet.add("Banana");
        hashSet.add("Banana");
        hashSet.add("asfdfg");
        hashSet.add("asfdhjhgfg");
        System.out.println("HashSet: " + hashSet);

        if(hashSet.contains("Apple")) {
            System.out.println("Apple is in the fruit");
        }

        if(hashSet.contains("Orange")) {
            System.out.println("Orange is in the fruit");
        }


        //remove
        if(hashSet.contains("Banana")) {
            System.out.println("Banana is in the fruit");
            hashSet.remove("Banana");
            System.out.println("After remove: " + hashSet);
        }



    }
}