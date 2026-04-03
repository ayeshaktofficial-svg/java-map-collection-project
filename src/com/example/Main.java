package com.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Map<String, String> dictionary = new HashMap<>();

        for(int i = 1; i <= 5; i++) {
            System.out.print("Enter word: ");
            String word = sc.nextLine();

            System.out.print("Enter meaning: ");
            String meaning = sc.nextLine();

            dictionary.put(word, meaning);
        }

        System.out.print("Enter word to search: ");
        String searchWord = sc.nextLine();

        if(dictionary.containsKey(searchWord)) {
            System.out.println("Meaning: " + dictionary.get(searchWord));
        } else {
            System.out.println("Word not found in the dictionary");
        }
    }
}