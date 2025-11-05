/**
 * Java program to find numbers dividable by 3.
 */

package com.numbers;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating ArrayList of integer numbers
        List<Integer> list = new ArrayList<>();

        // Adding 21 elements to a list
        for (int index = 0; index < 21; index++){

            list.add(new Random().nextInt(100));

        }

        // Checking if numbers are dividable by 3 and printing result to console
        for (int index = 0; index < 21; index++){

            // Condition
            if (list.get(index) % 3 == 0){

                System.out.println(list.get(index) + " is dividable by 3.");

            } else {

                System.out.println(list.get(index) + " is not dividable by 3.");

            }
        }
    }
}