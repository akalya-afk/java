package Basics;

import java.util.Arrays;


public class SecoLarge {
    public static void main(Stringss[] args) {
        // Example array
        int[] numbers = {12, 35, 1, 10, 34, 1};
        
        // Step 1: Sort the array in ascending order by swapping
        for (int i = 0; i < numbers.length - 1; i++) {  // Loop through the array
            for (int j = 0; j < numbers.length - i - 1; j++) {  // Loop to compare each element
                if (numbers[j] > numbers[j + 1]) {  // Compare two adjacent elements
                    // Swap if the current element is bigger than the next one
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
        
        // Step 2: Print the sorted array
        System.out.print("Sorted Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        // Step 3: Print the second last element of the sorted array
        if (numbers.length >= 2) {
            System.out.println("Second Last Element: " + numbers[numbers.length - 2]);
        } else {
            System.out.println("Array is too small to have a second last element.");
        }
    }
}
