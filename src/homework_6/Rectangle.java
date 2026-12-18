package homework_6;

public class Rectangle extends Figure{
    private double a;
    private double b;


    public Rectangle(double a, double b){
        this.a = a;
        this.b = b;
    }

    public  void schet_plosh(){
        double sum = this.a * this.b;
        System.out.println("Площадь прямоугольника :" + sum );
    }

    public void schet_perimetr(){
        double sum = 2 * (this.a + this.b);
        System.out.println("Периметр прямоугольника :" + sum );
    }
}
