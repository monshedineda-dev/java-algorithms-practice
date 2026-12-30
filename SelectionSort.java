/*
 * Program Title:   Selection Sort
 * Programmer:      Neda Monshedi
 * Compiled Date:   11/25/2025
 * Due Date:        12/11/2025
 *
 * Description: Reads integers from 10000Numbers.txt, validates range [1..1000],
 *              writes invalid tokens to error.txt, sorts valid numbers using
 *              Selection Sort, and reports the comparison count.
 */
package sorting;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SelectionSort {

    public static void main(String[] args) throws FileNotFoundException {
        File inputFile = new File("10000Numbers.txt");
        List<Integer> validList = new ArrayList<>();

        try (Scanner scanner = new Scanner(inputFile);
             PrintWriter errorWriter = new PrintWriter("error.txt")) {

            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    int value = scanner.nextInt();
                    if (value >= 1 && value <= 1000) {
                        validList.add(value);
                    } else {
                        errorWriter.printf("%d is invalid (must be 1-1000)%n", value);
                    }
                } else {
                    String token = scanner.next();
                    errorWriter.printf("%s is invalid (not an integer)%n", token);
                }
            }
        }

        int[] numbers = validList.stream().mapToInt(Integer::intValue).toArray();

        System.out.println("Numbers before sorting:");
        printArray(numbers);

        int comparisons = selectionSort(numbers);

        System.out.println("Sorted numbers:");
        printArray(numbers);
        System.out.println("Comparisons: " + comparisons);
    }

    public static int selectionSort(int[] numbers) {
        int comparisons = 0;

        for (int i = 0; i < numbers.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < numbers.length; j++) {
                comparisons++;
                if (numbers[j] < numbers[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = numbers[i];
                numbers[i] = numbers[minIndex];
                numbers[minIndex] = temp;
            }
        }
        return comparisons;
    }

    private static void printArray(int[] numbers) {
        for (int value : numbers) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
