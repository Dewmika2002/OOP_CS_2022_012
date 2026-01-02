package LW_04;

import java.util.Scanner;

public class Q11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int random = (int)(Math.random() * 101);

        System.out.print("Guess a number generated between 0 and 100 : ");
        int number = sc.nextInt();


        if(number == random){
            System.out.println("Great !! you are successfully guessed");
        }

        else if (number > random) {
            System.out.println("Generated number : " + random);
            System.out.println("Unfortunately! number is higher than you guessed");
        }

        else{
            System.out.println("Generated number : " + random);
            System.out.println("Unfortunately! number is lower than you guessed");
        }

        sc.close();

    }
}
