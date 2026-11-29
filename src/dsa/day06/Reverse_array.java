package dsa.day06;

import java.util.Arrays;

public class Reverse_array {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50,60};

        int j=arr.length-1;
        for(int i=0;i<arr.length/2;i++){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            j--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
