
package dsa.day12;

import java.util.Arrays;
import java.util.Scanner;

public class ReshapeMatrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter original rows and columns:");
        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] mat = new int[m][n];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter new rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();

        if (r * c != m * n) {
            System.out.println("Reshape not possible.");
        } else {

            int[][] mat1 = new int[r][c];

            int k = 0, x = 0;

            for (int i = 0; i < mat.length; i++) {
                for (int j = 0; j < mat[i].length; j++) {

                    mat1[k][x++] = mat[i][j];

                    if (x == c) {
                        x = 0;
                        k++;
                    }
                }
            }

            System.out.println("Reshaped Matrix:");

            for (int[] row : mat1) {
                System.out.println(Arrays.toString(row));
            }
        }

        sc.close();
    }
}
