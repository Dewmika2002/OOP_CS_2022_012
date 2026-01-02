package LW_03;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit : ");

        double inputFahrenheit = sc.nextDouble();

        Temperature temp = new Temperature();

        temp.setFahrenheit(inputFahrenheit);

        System.out.println("Temperature in celsius : " + temp.toCelsius());

    }
}
