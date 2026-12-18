package homework_6;

public class Triangle extends Figure{
    private double a;
    private double h;
    private double b;
    private double c;
    private boolean pl_or_pr;

    public Triangle(double a, double h){
        this.a = a;
        this.h = h;
        pl_or_pr = true;
    }

    public Triangle(double a, double b,double c){
        this.a = a;
        this.b = b;
        this.c = c;
        pl_or_pr = false;
    }

    public  void schet_plosh(){
        if(pl_or_pr){
            double sum = 0.5 * this.a * this.h;
            System.out.println("Площадь треугольника :" + sum );
        } else {
            System.out.println("Error");
        }
    }

    public void schet_perimetr(){
        if(!pl_or_pr){
            double sum = this.a + this.b + this.c;
            System.out.println("Периметр треугольника :" + sum );
        } else {
            System.out.println("Error");
        }
    }

}
