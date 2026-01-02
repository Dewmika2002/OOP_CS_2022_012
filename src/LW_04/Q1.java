package LW_04;

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first value : ");
        int value1 = sc.nextInt();

        System.out.print("Enter second value : ");
        int value2 = sc.nextInt();

        System.out.print("Enter third value : ");
        int value3 = sc.nextInt();

        if(value2 > value1 && value3 > value1){
            System.out.println("The minimum value is " + value1);
        }
        else if (value2 > value3) {
            System.out.println("The minimum value is " + value3);
        }
        else{
            System.out.println("The minimum value is " + value3);
        }
    }
}
