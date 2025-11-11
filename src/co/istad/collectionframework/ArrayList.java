package co.istad.collectionframework;

import java.util.List;

public class ArrayList {
    public static void main(String[] args) {
        List<Integer> oldNumbers = List.of(888,999);
        List<Integer> numbers = new java.util.ArrayList<>();
        // add new element into array list
        numbers.add(200);
        numbers.add(300);
        numbers.add(100);
        System.out.println("Add array list : "+numbers);
        System.out.println("--------------------------");
        //update element of array list and delete 200 input 111
        numbers.set(0,111);
        System.out.println("Put into first element and delete : "+numbers);
        System.out.println("--------------------------");

        numbers.add(0,222);
        System.out.println("Add and no delete first element : "+numbers);
        System.out.println("--------------------------");

        numbers.addFirst(10);
        System.out.println("ADD first : "+numbers);
        System.out.println("--------------------------");
        numbers.addLast(20);
        System.out.println("ADD last : "+numbers);
        System.out.println("--------------------------");

        // remove array
        numbers.remove(Integer.valueOf(300));
        numbers.remove(0);


        System.out.println("Delete element : "+numbers);


        System.out.println("===========================");

        for(int i = 0 ; i<numbers.size(); i++){

            System.out.println("normal for : " + numbers.get(i));
        }

        // Enhanced for or for each
        for(Integer num : numbers){
            System.out.println("Enhance for : " + num);
        }



    }
}
