import homework_6.*;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       //Scanner sc = new Scanner(System.in);
        System.out.println("Домашнее задание 6 : ");
        //int Lesson = sc.nextInt();
        task_hw_6_1();
    }

    private static void task_hw_6_1() {

        System.out.println("Вывод названия проффесий : ");
        Director d = new Director();
        d.print_proffesional();
        Workers w = new Workers();
        w.print_proffesional();
        Accountant a = new Accountant();
        a.print_proffesional();

        System.out.println("Расчет площади или периметра фигур : ");
        System.out.println("Треугольник (площадь) - введите основание и высоту : ");
        Scanner sc = new Scanner(System.in);
        int zn1 = sc.nextInt();
        int zn2 = sc.nextInt();
        System.out.println("Площадь");
        Triangle tg1 = new Triangle(zn1,zn2);
        tg1.schet_plosh();
        System.out.println("Треугольник (периметр) - введите все три длинны : ");
        zn1 = sc.nextInt();
        zn2 = sc.nextInt();
        int zn3 = sc.nextInt();
        System.out.println("Периметр");
        Triangle tg2 = new Triangle(zn1,zn2,zn3);
        tg2.schet_perimetr();

        System.out.println("Прямоугольник (площадь и периметр) - введите длинну и высоту : ");
        zn1 = sc.nextInt();
        zn2 = sc.nextInt();
        System.out.println("Площадь");
        Rectangle rt1 = new Rectangle(zn1,zn2);
        rt1.schet_plosh();
        System.out.println("Периметр");
        rt1.schet_perimetr();

        System.out.println("Круг (площадь и периметр) - введите радиус : ");
        zn1 = sc.nextInt();
        System.out.println("Площадь");
        Circle cr1 = new Circle(zn1);
        cr1.schet_plosh();
        System.out.println("Периметр");
        cr1.schet_perimetr();
    }
}