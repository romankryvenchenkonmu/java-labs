package ua.javalabs.lab2;

import java.util.Random;
import java.util.Scanner;

/**
 * Лабораторна робота 2: створення та обробка матриці цілих чисел.
 */
public final class MatrixApp {

    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 20;
    private static final int MIN_RANDOM_VALUE = 1;
    private static final int MAX_RANDOM_VALUE = 100;
    private static final int MANUAL_MODE = 1;
    private static final int RANDOM_MODE = 2;

    private MatrixApp() {
    }

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int width = readIntInRange(scanner, "Ширина матриці (1-20): ",
                MIN_SIZE, MAX_SIZE);
        int height = readIntInRange(scanner, "Висота матриці (1-20): ",
                MIN_SIZE, MAX_SIZE);
        int mode = readIntInRange(scanner,
                "Створення матриці (1 - вручну, 2 - випадково): ",
                MANUAL_MODE, RANDOM_MODE);

        int[][] matrix = mode == MANUAL_MODE
                ? createManualMatrix(scanner, width, height)
                : createRandomMatrix(width, height);

        printMatrix(matrix);
        printStatistics(matrix);
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Потрібно ввести ціле число типу int.");
            System.out.print(prompt);
        }
        return scanner.nextInt();
    }

    private static int readIntInRange(Scanner scanner, String prompt,
                                      int min, int max) {
        int value = readInt(scanner, prompt);
        while (value < min || value > max) {
            System.out.printf("Число має бути від %d до %d.%n", min, max);
            value = readInt(scanner, prompt);
        }
        return value;
    }

    private static int[][] createManualMatrix(Scanner scanner,
                                              int width, int height) {
        int[][] matrix = new int[height][width];
        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++) {
                String prompt = String.format("Елемент [%d][%d]: ",
                        row + 1, column + 1);
                matrix[row][column] = readInt(scanner, prompt);
            }
        }
        return matrix;
    }

    private static int[][] createRandomMatrix(int width, int height) {
        Random random = new Random();
        int[][] matrix = new int[height][width];
        for (int row = 0; row < height; row++) {
            for (int column = 0; column < width; column++) {
                matrix[row][column] = random.nextInt(MIN_RANDOM_VALUE,
                        MAX_RANDOM_VALUE + 1);
            }
        }
        return matrix;
    }

    private static void printMatrix(int[][] matrix) {
        int cellWidth = Math.max(
                String.valueOf(findMin(matrix)).length(),
                String.valueOf(findMax(matrix)).length()) + 1;
        String cellFormat = "%" + cellWidth + "d";

        System.out.println("Матриця:");
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf(cellFormat, value);
            }
            System.out.println();
        }
    }

    private static void printStatistics(int[][] matrix) {
        System.out.println("Мінімальний елемент: " + findMin(matrix));
        System.out.println("Максимальний елемент: " + findMax(matrix));
        System.out.printf("Середнє арифметичне: %.4f%n",
                calculateArithmeticMean(matrix));

        double geometricMean = calculateGeometricMean(matrix);
        if (Double.isNaN(geometricMean)) {
            System.out.println("Середнє геометричне не визначене: "
                    + "у матриці є від'ємні елементи.");
        } else {
            System.out.printf("Середнє геометричне: %.4f%n", geometricMean);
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

    private static double calculateArithmeticMean(int[][] matrix) {
        long sum = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                sum += value;
            }
        }
        return (double) sum / countElements(matrix);
    }

    /*
     * Добуток великої кількості чисел не вміщується в числові типи,
     * тому середнє геометричне рахується через суму логарифмів.
     * Для нульового елемента log(0) дає -Infinity, а результат - 0.
     */
    private static double calculateGeometricMean(int[][] matrix) {
        double logarithmSum = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                if (value < 0) {
                    return Double.NaN;
                }
                logarithmSum += Math.log(value);
            }
        }
        return Math.exp(logarithmSum / countElements(matrix));
    }

    private static int countElements(int[][] matrix) {
        return matrix.length * matrix[0].length;
    }
}
