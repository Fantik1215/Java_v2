import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ввод номера задания : ");
        int Lesson = sc.nextInt();
        switch (Lesson) {
            case 2:
                task2();
            default:
                NoneTask();
        }
    }

    private static void task2() {
        label63:
        {
            Scanner sc = new Scanner(System.in);
            System.out.println("Ввод номера задания : ");
            int Lesson = sc.nextInt();
            switch (Lesson) {
                case 1:
                    Scanner numsc = new Scanner(System.in);
                    System.out.println("Ввод числа");
                    int num = numsc.nextInt();
                    if (num % 2 == 0) {
                        System.out.println("Число четное ");
                    } else {
                        System.out.println("Число не четное ");
                    }
                case 2:
                    Scanner numsc2 = new Scanner(System.in);
                    System.out.println("Ввод температуры");
                    int num2 = numsc2.nextInt();
                    if (num2 > -5) {
                        System.out.println("Warm");
                    } else if (num2 < -5 && num2 > -20) {
                        System.out.println("Normal");
                    } else {
                        System.out.println("Cold");
                    }
                case 3:
                    System.out.println("Квадраты чисел от 10 до 20 : ");

                    for (int i = 10; i <= 20; ++i) {
                        System.out.print(i * i + " ");
                    }
                case 4:
                    break;
                case 5:
                    break label63;
                default:
                    return;
            }

            int i = 0;
            System.out.println("Вывод умнажения 7 на 2 :");

            while (i < 98) {
                System.out.print(i + 7 + " ");
                i += 7;
            }
        }
    }

    private static void NoneTask() {
        System.out.println("Goodbye");
    }
}