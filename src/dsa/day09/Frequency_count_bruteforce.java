
package dsa.day09;

import java.util.Scanner;

public class Frequency_count_bruteforce {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int[] arr = new int[5];
        int[] arr1 = new int[5];

        System.out.println("Enter the array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }

        // Stage 1: Store distinct elements
        int j = 0;
        arr1[j] = arr[0];
        j++;

        for (int i = 1; i < arr.length; i++) {
            boolean found = false;
            for (int k = 0; k < j; k++) {
                if (arr[i] == arr1[k]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                arr1[j] = arr[i];
                j++;
            }
        }
        // Stage 2: Count frequencies
        for (int k = 0; k < j; k++) {
            int count = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == arr1[k]) {
                    count++;
                }
            }
            System.out.println("Element " + arr1[k]
                    + " appears " + count + " times");
        }

        s.close();
    }
}
