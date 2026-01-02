package LW_04;

import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to get multiplication table : ");
        int number = sc.nextInt();

        System.out.println();
        System.out.println("--- Multiplication table ---");
        System.out.println();

        for (int i = 1; i <= 10; i++){

            int result;

            result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }

        sc.close();

    }
}
