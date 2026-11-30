package dsa.day08;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayDeletioninplace {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] arr = new int[5];
        int size = arr.length;
        System.out.println("Enter the array elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }
        System.out.println("Enter the position to delete:");
        int pos = s.nextInt();
        if (pos < 0 || pos > arr.length - 1) {
            System.out.println("Enter valid position to delete");
            return;
        }
        for (int i = pos; i < arr.length-1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length-1]=0;
        size--;
        System.out.println(Arrays.toString(arr));
    }
}