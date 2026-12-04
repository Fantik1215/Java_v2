import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ввод номера задания : ");
        int Lesson = sc.nextInt();
        switch (Lesson) {
            case 1:
                task1();
            default:
                NoneTask();
        }
    }

    private static void NoneTask() {
        System.out.println("Goodbye");
    }

    private static void task1() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ввод номера задания : ");
        int zd = sc.nextInt();
        if (zd == 1) {
            System.out.println("Введите b :");
            int b = sc.nextInt();
            System.out.println("Введите c :");
            int c = sc.nextInt();
            int a = 4 * (b + c - 1) / 2;
            System.out.println("Ответ : " + a);
        }

        if (zd == 2) {
            System.out.println("Введите n :");
            int n = sc.nextInt();
            n = n / 10 + n % 10;
            System.out.println("Ответ : " + n);
        }

        if (zd == 3) {
            System.out.println("Введите n :");
            int n = sc.nextInt();
            n = n / 100 + n / 10 % 10 + n % 10;
            System.out.println("Ответ : " + n);
        }

        if (zd == 4) {
            System.out.println("Введите n :");
            double n = sc.nextDouble();
            System.out.println("Ответ : " + (int)(n + (double)0.5F));
        }

        if (zd == 5) {
            System.out.println("Введите a :");
            int a = sc.nextInt();
            System.out.println("Введите b :");
            int b = sc.nextInt();
            double q = (double)a / (double)b;
            System.out.println("Ответ : " + q);
        }

        if (zd == 5) {
            System.out.println("Введите a :");
            int a = sc.nextInt();
            System.out.println("Введите b :");
            int b = sc.nextInt();
            double q = (double)a / (double)b;
            System.out.println("Ответ : " + q);
        }

        if (zd == 6) {
            System.out.println("Введите a :");
            int a = sc.nextInt();
            System.out.println("Введите b :");
            int b = sc.nextInt();
            System.out.println("Ответ a : " + b);
            System.out.println("Ответ b : " + a);
        }

        if (zd == 7) {
            System.out.println("Введите a :");
            int a = sc.nextInt();
            System.out.println("Введите b :");
            int b = sc.nextInt();
            a += b;
            b = a - b;
            a -= b;
            System.out.println("Ответ a : " + a);
            System.out.println("Ответ b : " + b);
        }
    }


}