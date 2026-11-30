package dsa.day08;

import java.util.Arrays;

public class ArrayInsertion {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,7};
        int position=4;
        int val=5;
        int[] newArr=new int[arr.length+1];
        for(int i=0;i<newArr.length;i++){
            if(i==position){
                newArr[i]=val;
            } else if (i < position) {
                newArr[i]=arr[i];
            }
            else{
                newArr[i]=arr[i-1];
            }
        }
        System.out.println(Arrays.toString(newArr));
    }
}
