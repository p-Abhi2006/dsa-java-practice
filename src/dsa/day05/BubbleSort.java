package dsa;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        int flag;
        int []arr=new int[5];
        System.out.println("Enter the array elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=s.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length-1;i++){
            flag=0;
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    flag=1;
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
            if(flag==0){ break;}
        }System.out.println("Sorted array:");
        System.out.println(Arrays.toString(arr));
    }}
// Approach 1: Basic Bubble Sort (Brute Force)
// Compares adjacent elements in every pass.
// Does not reduce the number of comparisons after each pass.

// Approach 2: Improved Bubble Sort
// Reduces the inner loop range after every pass.
// The largest element is already placed at the end,
// so there is no need to compare it again.

// Approach 3: Optimized Bubble Sort using a flag
// Uses a flag to detect whether any swapping occurred.
// If no swapping occurs in a complete pass,
// the array is already sorted, so the algorithm terminates early.