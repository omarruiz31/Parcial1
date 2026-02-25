public class Triangle extends GeometricObject{
    private double side1;
    private double side2;
    private double side3;

    public Triangle(){
        this.side1 = 2;
        this.side2 = 5;
        this.side3 = 7;
    }

    public Triangle(double side1,double side2, double side3,String color,boolean filled) throws IlegalTriangleExcepcion{
        super(color,filled);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;

        if (!(side1 + side2 > side3)){
            throw new IlegalTriangleExcepcion("Infriges la regla del triangulo");
        }
        if (!(side2 + side3 > side1)){
            throw new IlegalTriangleExcepcion("Infriges la regla del triangulo");
        }
        if (!(side1 + side3 > side2)){
            throw new IlegalTriangleExcepcion("Infriges la regla del triangulo");
        }
    }

    public double getSide1(){
        return side1;
    }
    public double getSide2(){
        return side2;
    }
    public double getSide3(){
        return side3;
    }

    public double getArea(){
        double s = (side1 + side2 +side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    public double getPerimeter(){
        return side1 + side2 + side3;
    }


    @Override
    public String toString(){
        return String.format("Triangulo \n lado1:%f\n lado2: %f\n lado3: %f\n color: %s\n perimetro: %f\n area: %f\n esta relleno?: %b",getSide1(),getSide2(),getSide3(),getColor(),getPerimeter(),getArea(),isFilled());
    }
}
