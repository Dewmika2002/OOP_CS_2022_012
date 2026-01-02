package LW_02;

import java.util.Scanner;

public class Q_04 {
    public static void main(String[] args) {
        int numbers[] = new int[5];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter five numbers : ");

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter value " + (i + 1) + " : ");
            numbers[i] = sc.nextInt();
        }

        int largest = 0;
        int second_largest = 0;

        for (int i = 0; i < 5; i++) {
            if (numbers[i] > largest) {
                second_largest = largest;
                largest = numbers[i];
            } else if (numbers[i] > second_largest && numbers[i] != largest) {
                second_largest = numbers[i];
            }
        }

        System.out.println("Second largest number is : " + second_largest);

    }
}