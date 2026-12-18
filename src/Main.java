import homework_5.ATM;
import homework_5.CreditCard;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        System.out.println("Домашнее задание 5 : ");
        //int Lesson = sc.nextInt();
        task_1();
    }

    private static void task_1() {
        CreditCard Alex = new CreditCard("Alex", 1000);
        CreditCard Sofa = new CreditCard("Sofa", 1000);
        CreditCard Jeck = new CreditCard("Jeck", 1000);

        Scanner sc = new Scanner(System.in);
        Boolean t = true;
        int sum_oper = 0;

        while(t) {
            System.out.println("Выберите номер человека : 1.Алекс 2.Софа 3.Джек");
            int choose_whocard = sc.nextInt();
            System.out.println("Выберите номер операции : 1.Пополнение 2.Снятие 3.Просмотр  - Для выхода любая другая цифра");
            int choose_oper = sc.nextInt();
            if(choose_oper == 1 || choose_oper == 2){
                System.out.println("Введите сумму :");
                sum_oper = sc.nextInt();
            }
            switch(choose_whocard){
                case 1:
                    switch (choose_oper){
                        case 1:
                            Alex.Dep(sum_oper);
                            break;
                        case 2:
                            Alex.Drawal(sum_oper);
                            break;
                        case 3:
                            Alex.Ost();
                            break;
                        default:
                            t = false;
                            break;

                    }
                    break;
                case 2:
                    switch (choose_oper){
                        case 1:
                            Sofa.Dep(sum_oper);
                            break;
                        case 2:
                            Sofa.Drawal(sum_oper);
                            break;
                        case 3:
                            Sofa.Ost();
                            break;
                        default:
                            t = false;
                            break;
                    }
                    break;
                case 3:
                    switch (choose_oper){
                        case 1:
                            Jeck.Dep(sum_oper);
                            break;
                        case 2:
                            Jeck.Drawal(sum_oper);
                            break;
                        case 3:
                            Jeck.Ost();
                            break;
                        default:
                            t = false;
                            break;
                    }
                    break;
                default:
                    t = false;
            }
        }

        task_2();
    }

    private static void task_2() {
        ATM wk1 = new ATM(5,4,3);

        Scanner sc = new Scanner(System.in);
        Boolean t = true;
        int sum_oper = 0;

        while(t) {
            System.out.println("Выберите номер операции : 1.Пополнение 2.Снятие 3.Просмотр  - Для выхода любая другая цифра");
            int choose_oper = sc.nextInt();
            switch (choose_oper) {
                case 1:
                    System.out.println("Введите количество купюр номиналом 20");
                    int cnt20 = sc.nextInt();
                    System.out.println("Введите количество купюр номиналом 50");
                    int cnt50 = sc.nextInt();
                    System.out.println("Введите количество купюр номиналом 100");
                    int cnt100 = sc.nextInt();
                    wk1.dep(cnt20, cnt50, cnt100);
                    break;
                case 2:
                    System.out.println("Введите сумму снятия (она должна быть кратной 10)");
                    int sum = sc.nextInt();
                    wk1.withdraw(sum);
                    break;
                case 3:
                    System.out.println("Осаток");
                    wk1.printDispensed();
                    break;
                default:
                    t = false;

            }
        }
    }
}