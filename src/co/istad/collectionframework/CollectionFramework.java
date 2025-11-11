package co.istad.collectionframework;

import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class CollectionFramework {
    public static void main(String[] args) {

        // how to create array list
        //1. use polymorphism
        List<Integer> numbers = new ArrayList<>();
//        numbers.add(100);
//        numbers.add(111);
//        numbers.add(222);
//        numbers.remove(1);

        //2. normal
        ArrayList<Integer> normalNumbers = new ArrayList<>();

        //Print array
        System.out.println(numbers);
        System.out.println(normalNumbers);


        // Normal or static array
//        int[] numbers = new int[5];

        // Dynamic array
//        List<Integer> numbersArray = new ArrayList<>();
    }
}
