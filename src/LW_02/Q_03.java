package LW_02;

import java.security.DigestOutputStream;
import java.util.Scanner;

public class Q_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows : ");
        int rows = sc.nextInt();

        for(int count = 0; count < rows; count++){

            for(int spaces = count; spaces< rows; spaces++){
                System.out.print(" ");
            }

            for(int stars = 1; stars <= (2 * count - 1) ; stars++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
