public class Circle  extends GeometricObject{
    private double radius;

    public Circle(){
        this.radius = 0;
    }

    public Circle(double radius){
        this.radius = radius;
    }

    public Circle(double radius, String color,boolean filled){
        super(color,filled);
        this.radius = radius;
    }

    public double getRadius(){
        return radius;
    }

    public void setRadius(double radius){
        this.radius = radius;
    }

    public double getArea(){
        return Math.PI * (radius * radius);
    }

    public double getPerimeter(){
        return Math.PI * (radius * 2);
    }

    public double getDiamter(){
        return radius * 2;
    }

    public void printCircle(){
        System.out.println("Soy un circulo color: " + getColor() + "con radio: " + getRadius() + "diametro: " + getDiamter() + " perimetro: " + getPerimeter() + "y area: " +getArea());
    }
}
