package homework_6;

public class Circle extends Figure{
    private double r;

    public Circle(double r){
        this.r = r;
    }

    public  void schet_plosh(){
        double sum = Math.PI * (this.r * this.r) ;
        System.out.println("Площадь круга :" + sum );
    }

    public void schet_perimetr(){
        double sum = 2 * Math.PI * this.r;
        System.out.println("Периметр круга :" + sum );
    }
}
