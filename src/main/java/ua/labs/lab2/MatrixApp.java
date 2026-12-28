package ua.labs.lab2;

import java.util.Random;
import java.util.Scanner;

/** Creates an integer matrix and calculates its characteristics. */
public class MatrixApp {

    private static final int MAX_SIZE = 20;
    private static final int RANDOM_MIN = 1;
    private static final int RANDOM_MAX = 100;
    private static final int MANUAL_MODE = 1;
    private static final int RANDOM_MODE = 2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int height = readInRange(scanner, "Висота (1-20): ", 1, MAX_SIZE);
        int width = readInRange(scanner, "Ширина (1-20): ", 1, MAX_SIZE);
        int mode = readInRange(scanner, "1 - вручну, 2 - випадково: ",
                MANUAL_MODE, RANDOM_MODE);
        int[][] matrix = mode == MANUAL_MODE
                ? createManually(scanner, height, width)
                : createRandomly(height, width);

        printMatrix(matrix);
        System.out.println("Мінімум: " + findMin(matrix));
        System.out.println("Максимум: " + findMax(matrix));
        System.out.printf("Середнє арифметичне: %.3f%n",
                arithmeticMean(matrix));
        printGeometricMean(matrix);
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Потрібне ціле число: ");
        }
        return scanner.nextInt();
    }

    private static int readInRange(Scanner scanner, String prompt,
                                   int min, int max) {
        int value = readInt(scanner, prompt);
        while (value < min || value > max) {
            System.out.println("Значення поза межами " + min + "-" + max);
            value = readInt(scanner, prompt);
        }
        return value;
    }

    private static int[][] createManually(Scanner scanner,
                                          int height, int width) {
        int[][] matrix = new int[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                matrix[i][j] = readInt(scanner,
                        "a[" + i + "][" + j + "] = ");
            }
        }
        return matrix;
    }

    private static int[][] createRandomly(int height, int width) {
        Random random = new Random();
        int[][] matrix = new int[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                matrix[i][j] = random.nextInt(RANDOM_MIN, RANDOM_MAX + 1);
            }
        }
        return matrix;
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%6d", value);
            }
            System.out.println();
        }
    }

    private static int findMin(int[][] matrix) {
        int min = matrix[0][0];
        for (int[] row : matrix) {
            for (int value : row) {
                min = Math.min(min, value);
            }
        }
        return min;
    }

    private static int findMax(int[][] matrix) {
        int max = matrix[0][0];
        for (int[] row : matrix) {
            for (int value : row) {
                max = Math.max(max, value);
            }
        }
        return max;
    }

    private static double arithmeticMean(int[][] matrix) {
        double sum = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                sum += value;
            }
        }
        return sum / (matrix.length * matrix[0].length);
    }

    /* Logarithms are used to avoid overflow of the product. */
    private static void printGeometricMean(int[][] matrix) {
        if (findMin(matrix) < 0) {
            System.out.println("Середнє геометричне не визначене "
                    + "для від'ємних елементів");
            return;
        }
        double logSum = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                logSum += Math.log(value);
            }
        }
        double mean = Math.exp(logSum / (matrix.length * matrix[0].length));
        System.out.printf("Середнє геометричне: %.3f%n", mean);
    }
}
