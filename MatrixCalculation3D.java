package ite.matrix;

import java.util.Scanner;

public class MatrixCalculation3D {

    static Scanner scanner = new Scanner(System.in);

    static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.print("[ ");
            for (int val : row) {
                System.out.printf("4%d ", val);
            }
            System.out.print("  ]");
        }
    }

    static int[][][] readBothMatrices(Scanner scanner) {
        int[][][] matrices = new int[2][2][2];  // 3D array!

        String[] names = {"A", "B"};
        for (int m = 0; m < 2; m++) {
            System.out.println("Enter values for Matrix " + names[m] + ":");
            for (int i = 0; i < 2; i++)
                for (int j = 0; j < 2; j++) {
                    System.out.print("  [" + i + "][" + j + "]: ");
                    matrices[m][i][j] = MatrixCalculation3D.scanner.nextInt();
                }
        }
        return matrices;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // All data lives in one 3D array
        int[][][] matrices = readBothMatrices(scanner);

        int[][] A = matrices[0];   // shortcut to Matrix A
        int[][] B = matrices[1];   // shortcut to Matrix B

        System.out.println("\n--- Choose an operation ---");
        System.out.println("1. Addition       (A + B)");
        System.out.println("2. Subtraction    (A - B)");
        System.out.println("3. Multiplication (A × B)");
        System.out.println("4. Transpose      (only uses A)");
        System.out.print("Enter choice (1-4): ");
        int choice = sc.nextInt();

        int[][] result = new int[2][2];
        String label = "";

        switch (choice) {
            case 1:
                label = "A + B";
                for (int i = 0; i < 2; i++)
                    for (int j = 0; j < 2; j++)
                        result[i][j] = matrices[0][i][j] + matrices[1][i][j];
                break;
            case 2:
                label = "A - B";
                for (int i = 0; i < 2; i++)
                    for (int j = 0; j < 2; j++)
                        result[i][j] = matrices[0][i][j] - matrices[1][i][j];
                break;
            case 3:
                label = "A × B";
                for (int i = 0; i < 2; i++)
                    for (int j = 0; j < 2; j++)
                        for (int k = 0; k < 2; k++)
                            result[i][j] += matrices[0][i][k] * matrices[1][k][j];
                break;
            case 4:
                label = "Transpose of A";
                for (int i = 0; i < 2; i++)
                    for (int j = 0; j < 2; j++)
                        result[i][j] = matrices[0][j][i];
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        System.out.println("\nResult of " + label + ":");
        printMatrix(result);
        sc.close();
    }

}
