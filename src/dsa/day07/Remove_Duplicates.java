package dsa.day07;

import java.util.Arrays;

public class Remove_Duplicates {
    public static void main(String[] args) {
        int[] arr =  {0,0,1,1,1,2,2,3,3,4};
        int j=0,count=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]!=arr[j]){
                j++;
                arr[j]=arr[i];
               count++;
        }
        }
 System.out.println("Count of unique elements:"+count);
    }
    }

