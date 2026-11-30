package dsa.day09;

import java.util.Scanner;

public class Check_Array_isSorted {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }
        boolean isascending = true, isdescending = true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                isascending = false;
            }
            if (arr[i] > arr[i - 1]) {
                isdescending = false;
            }
        }
        if (isascending && isdescending) {
            System.out.println("All elements are equal");
        } else if (isascending) {
            System.out.println("Array is ascending");
        } else if (isdescending) {
            System.out.println("Array is descending");
        } else {
            System.out.println("Array is not sorted");
        }
    }}