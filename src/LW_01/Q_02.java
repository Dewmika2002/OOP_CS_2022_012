package LW_01;

import java.util.Scanner;

public class Q_02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your first name : ");
        String firstName = input.next();

        System.out.println("Enter your middle name : ");
        String middleName = input.next();

        System.out.println("Enetr your last name : ");
        String lastName = input.next();

        System.out.println(lastName + "," + " " + firstName + " " + middleName.substring(0, 1));
    }
}
