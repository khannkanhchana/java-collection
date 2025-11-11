package co.istad.collectionframework;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        // Generic Type must be any class
        // Generic type cannot be primitive type
        List<String> players = new ArrayList<>();
        players.add("Vini");
        players.add("Messi");

        List<Double> rating = new ArrayList<>();
        rating.add(9.9);
        rating.add(9.8);

        for(int i = 0 ; i<players.size();i++){

            System.out.println(players.get(i)+ " has rating : " + rating.get(i));
        }
    }
}
