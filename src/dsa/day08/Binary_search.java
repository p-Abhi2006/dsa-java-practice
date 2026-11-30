package dsa.day08;

import java.util.Scanner;

public class Binary_search {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int[] arr = new int[9];
        System.out.println("Enter the array elements in sorted order:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }
        System.out.println("Enter target:");
        int target = s.nextInt();
        int high=arr.length-1;
        int low=0;
        while(low<=high){
        int mid=(low+high)/2;
        if(target==arr[mid]){
            System.out.println("Element found at "+mid);
            return;
        } else if (arr[mid]<target) {
            low=mid+1;
         }
        else{
            high=mid-1;
        }
        }
        System.out.println("Element not found");
    }
}
