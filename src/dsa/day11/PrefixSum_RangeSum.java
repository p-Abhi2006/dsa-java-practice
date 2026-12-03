package dsa.day11;

import java.util.Scanner;

public class PrefixSum_RangeSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] prefix = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Build prefix sum array
        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // Display prefix sum
        System.out.println("Prefix Sum Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }

        // Range sum query
        System.out.println("\nEnter starting index (l):");
        int l = sc.nextInt();

        System.out.println("Enter ending index (r):");
        int r = sc.nextInt();

        int sum;

        if (l == 0) {
            sum = prefix[r];
        } else {
            sum = prefix[r] - prefix[l - 1];
        }

        System.out.println("Range Sum: " + sum);

        sc.close();
    }
}