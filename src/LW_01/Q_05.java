package LW_01;

import java.util.Scanner;

class Circle {
    private double radius;

    public Circle() {
        radius = 0.0;
    }

    public Circle(double r) {
        radius = r;
    }

    public void setRadius(double r) {
        radius = r;
    }

    public double computeArea() {
        return Math.PI * radius * radius;
    }

    public double computeCircumference() {
        return 2 * Math.PI * radius;
    }
}

public class Q_05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter radius of the outer circle : ");
        double ro = scanner.nextDouble();

        System.out.print("Enter radius of the inner circle : ");
        double ri = scanner.nextDouble();

        Circle outerCircle = new Circle(ro);
        Circle innerCircle = new Circle(ri);

        double shadedArea = outerCircle.computeArea() - innerCircle.computeArea();
        System.out.println("Shaded area : " + shadedArea);
    }
}
