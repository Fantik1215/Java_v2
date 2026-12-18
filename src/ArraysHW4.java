import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class ArraysHW4 {
    public void task1(){
        System.out.println("Задание 1 : ");
        Random rand = new Random();
        int[][] arr = new int[rand.nextInt(10)][rand.nextInt(10)];
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите число : ");
        int randpoint = sc.nextInt();
        System.out.println("Полученный массив : ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = rand.nextInt(10) + randpoint;
            }
            System.out.println(Arrays.toString(arr[i]));
        }
        int point = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                point += arr[i][j];
            }
        }
        System.out.println("Сумма всех чисел массива : " + point);
    }

    public void task2(){

        System.out.println("Задание 2 - Шахматная доска : ");

        String[][] board = new String[8][8];

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if ((i + j) % 2 == 0) {
                    board[i][j] = "W";
                } else {
                    board[i][j] = "B";
                }
            }
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (j > 0) {
                    System.out.print(" ");
                }
                System.out.print(board[i][j]);
            }
                System.out.println();
        }

    }

    public void task3(){

        System.out.println("Задание 3 : ");

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите n : ");
        int n = scanner.nextInt();
        System.out.println("Введите m : ");
        int m = scanner.nextInt();

        int[][] a = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i % 2 == 0) {
                    a[i][j] = i * m + j;
                } else {
                    a[i][j] = i * m + (m - 1 - j);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.printf("%3d", a[i][j]);
            }
            System.out.println();
        }
    }
}
