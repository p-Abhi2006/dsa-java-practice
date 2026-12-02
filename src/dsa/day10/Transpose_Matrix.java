
package dsa.day10;

import java.util.Arrays;
import java.util.Scanner;

public class Transpose_Matrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows and columns:");
        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] matrix = new int[m][n];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int[][] matrix1 = new int[n][m];

        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                matrix1[i][j] = matrix[j][i];
            }
        }

        System.out.println("Transposed Matrix:");

        for (int[] row : matrix1) {
            System.out.println(Arrays.toString(row));
        }

        sc.close();
    }
}
