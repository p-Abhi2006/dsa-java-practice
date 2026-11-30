package dsa.day08;

import java.util.Arrays;
import java.util.Scanner;

public class Array_Insertion_inplace {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int []arr=new int[5];
        int size=4;
        System.out.println("Enter the array elements:");
        for(int i=0;i<arr.length-1;i++){
            arr[i]=s.nextInt();
        }
        System.out.println("Enter the position to insert:");
        int pos=s.nextInt();
        if(pos<0 ||pos>size){
            System.out.println("Enter valid position to insert");
            return;
        }
        System.out.println("Enter the value to insert:");
        int val=s.nextInt();
        for(int i=size;i>pos;i--){
            arr[i]=arr[i-1];
        }
        arr[pos]=val;
        size++;
        System.out.println(Arrays.toString(arr));
    }
}
