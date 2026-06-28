package utils;

import java.util.Arrays;

/**
 * A reusable utility class for common debugging and competitive programming tasks.
 */
public class Utility {
    public static void printArray(int[] array) {
        System.out.println(Arrays.toString(array));
    }

    public static void printArray(long[] array) {
        System.out.println(Arrays.toString(array));
    }

    public static void printArray(char[] array) {
        System.out.println(Arrays.toString(array));
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void printMatrix(char[][] matrix) {
        for (char[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void printSeparator() {
        System.out.println("----------------------------");
    }

    public static boolean isSorted(int[] array) {
        for (int index = 1; index < array.length; index++) {
            if (array[index - 1] > array[index]) {
                return false;
            }
        }
        return true;
    }

    public static int max(int a, int b) {
        return Math.max(a, b);
    }

    public static int min(int a, int b) {
        return Math.min(a, b);
    }
}
