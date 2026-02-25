import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Ingresa los 3 lados del triangulo");

            double side1 = sc.nextDouble();
            double side2 = sc.nextDouble();
            double side3 = sc.nextDouble();

            System.out.println("Estara relleno?");

            boolean filled = sc.nextBoolean();

            System.out.println("De que color es??");
            String color = sc.next();

            Triangle triangle = new Triangle(side1, side2, side3, color, filled);

            System.out.println(triangle);
        }catch (IlegalTriangleExcepcion e){
            System.out.println("Infringiste las reglas del triangulo\n la suma de 2 lados no debe ser mayor a el otro lado");
        }


    }


}
