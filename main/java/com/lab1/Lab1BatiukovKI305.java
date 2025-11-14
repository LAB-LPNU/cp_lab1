package main.java.com.lab1;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
/**
 *  Об'єкт класу <code>Lab1BatiukovKI305</code> друкує в консоль матрицю згідно варіанту
 * 
 */
public class Lab1BatiukovKI305 {
    /**
     * Точка входу
     * @param args аргументи подані з консолі
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Введення розміру матриці
        System.out.print("Введіть розмір квадратної матриці (n): ");

        int n;
        if (scanner.hasNextInt()) {
            n = scanner.nextInt();
            scanner.nextLine(); // очищення буфера
        } else {
            System.out.println("Помилка: Розмір має бути цілим числом.");
            scanner.close();
            return;
        }

        if (n <= 0) {
            System.out.println("Помилка: Розмір має бути додатнім числом.");
            scanner.close();
            return;
        }

        // 2. Введення символу-заповнювача
        System.out.print("Введіть один символ-заповнювач: ");
        String input = scanner.nextLine().trim();

        if (input.length() != 1) {
            System.out.println("Помилка: Потрібно ввести лише один символ.");
            scanner.close();
            return;
        }

        char fillChar = input.charAt(0);

        // 3. Створення зубчастого масиву з нижнім трикутником
        char[][] jaggedArray = new char[n][];
        for (int i = 0; i < n; i++) {
            jaggedArray[i] = new char[i + 1]; // кожен рядок на 1 символ довший
            for (int j = 0; j <= i; j++) {
                if(i >= n/2 +n%2 && j <= n/2 -n % 2 ){
                    jaggedArray[i][j] = ' ';
                }
                else {
                    jaggedArray[i][j] = fillChar;
                }
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
            for (char[] row : jaggedArray) {
                for (char c : row) {
                    System.out.print(c + " ");
                    writer.write(c + " ");
                }
                writer.write('\n');
                System.out.println();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        scanner.close();
    }
}
