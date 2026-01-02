package LW_03;

import java.util.Scanner;

class Temperature {
    private double celsius;

    //constructors which give default values
    Temperature(){
        celsius = 0.0;
    }

    //initalize when the object is created (constructor)
    Temperature(double celsius){
        this.celsius = celsius;
    }
    //turn celsius value and return it
    public double toCelsius(){
        return celsius;
    }
    //turn celsius value to fahrenheit return fahrenheit value
    public double toFahrenheit(){
        return ( celsius * 9 / 5) + 32;
    }
    //setter lets you change initialize object value
    public void  setCelsius(double celsius){
        this.celsius = celsius;
    }
    //turn fahrenheit value to Celsius
    public void setFahrenheit(double fahrenheit){
        this.celsius = (fahrenheit - 32) * 5 / 9;
    }

    // this class only stores values as Celsius
}

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius : ");
        double inputCelsius = sc.nextDouble();
        Temperature temp = new Temperature(inputCelsius);
        System.out.println("Temperature in Fahrenheit: " + temp.toFahrenheit());
    }
}
