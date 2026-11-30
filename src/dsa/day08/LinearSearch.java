package dsa.day08;
public class LinearSearch {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int target = 30;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                System.out.println("Element found at index " + i);
                return;
            }
        }

        System.out.println("Element not found");
    }
}
//Version 2 — For loop with break and boolean
//
//public class LinearSearch {
//    public static void main(String[] args) {
//
//        int[] arr = {10, 20, 30, 40, 50};
//        int target = 30;
//        boolean found = false;
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == target) {
//                System.out.println("Found at index " + i);
//                found = true;
//                break;
//            }
//        }
//
//        if (!found) {
//            System.out.println("Not found");
//        }
//    }
//}
//Version 3 — For loop with index variable
//
//public class LinearSearch {
//    public static void main(String[] args) {
//
//        int[] arr = {10, 20, 30, 40, 50};
//        int target = 30;
//        int index = -1;
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == target) {
//                index = i;
//                break;
//            }
//        }
//
//        if (index != -1) {
//            System.out.println("Found at index " + index);
//        } else {
//            System.out.println("Not found");
//        }
//    }
//}
//
//
//
//- -1 indicates that the element was not found.
//- Stores the index when found.
//        Version 4 — While loop
//
//public class LinearSearch {
//    public static void main(String[] args) {
//
//        int[] arr = {10, 20, 30, 40, 50};
//        int target = 30;
//
//        int i = 0;
//
//        while (i < arr.length && arr[i] != target) {
//            i++;
//        }
//
//        if (i < arr.length) {
//            System.out.println("Found at index " + i);
//        } else {
//            System.out.println("Not found");
//        }
//    }
//}
//Version 5 — Find all occurrences
//
//public class LinearSearch {
//    public static void main(String[] args) {
//
//        int[] arr = {10, 20, 30, 20, 50};
//        int target = 20;
//        boolean found = false;
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == target) {
//                System.out.println("Found at index " + i);
//                found = true;
//            }
//        }
//
//        if (!found) {
//            System.out.println("Not found");
//        }
//    }
//}