package LW_04;

import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);

        int menuChoice;
        double entreeTotal = 0;
        double sideTotal = 0;
        double drinkTotal = 0;
        double total;

        System.out.println("--- Welcome to the MyJava Lo-Fat Burgers !! ---");

        do{
            System.out.println();
            System.out.println("--- Main Menu ---");
            System.out.println("1. Entree");
            System.out.println("2. Side Dish");
            System.out.println("3. Drinks");
            System.out.println("Press 0 to finish order");
            System.out.println();
            System.out.print("What do you want ? : ");
            menuChoice = sc.nextInt();
            System.out.println();

            switch (menuChoice){
                case 1 :
                    System.out.println("1. Tofu Burger       $3.49");
                    System.out.println("2. Cajun Chicken     $4.59");
                    System.out.println("3. Buffalo Wings     $3.99");
                    System.out.println("4. Rainbow Fillet    $2.99");
                    System.out.print("Select Enteree : ");
                    entreeTotal += getEntree(sc.nextInt());
                    break;

                case 2 :
                    System.out.println("1. Rice Cracker     $0.79");
                    System.out.println("2. No-Salt Fries    $0.69");
                    System.out.println("3. Zucchini         $1.09");
                    System.out.println("4. Brown Rice       $0.59");
                    System.out.print("Select Side Dish : ");
                    sideTotal += getSide(sc.nextInt());
                    break;

                case 3 :
                    System.out.println("1. Cafe Mocha       $1.99");
                    System.out.println("2. Cafe Latte       $1.90");
                    System.out.println("3. Espresso         $2.49");
                    System.out.println("4. Oolong Tea       $0.99");
                    System.out.print("Select Drink : ");
                    drinkTotal += getDrinks(sc.nextInt());
                    break;

                case 0 :
                    System.out.println("Finishing order ....");
                    break;


                default :
                    System.out.println("Invalid Input !!!");

            }
        }while (menuChoice != 0);

        total = entreeTotal + sideTotal + drinkTotal;

        display(total);

    }


    public static double getEntree(int choice){
        switch (choice){
            case 1:
                return 3.49;
            case 2:
                return 4.59;
            case 3:
                return 3.99;
            case 4:
                return 2.99;
            default:
                return 0;
        }
    }

    public static double getSide(int choice) {
        switch (choice) {
            case 1:
                return 0.79;
            case 2:
                return 0.69;
            case 3:
                return 1.09;
            case 4:
                return 0.59;
            default:
                return 0;
        }
    }

    public static double getDrinks(int choice) {
        switch (choice) {
            case 1:
                return 1.99;
            case 2:
                return 1.90;
            case 3:
                return 2.49;
            case 4:
                return 0.99;
            default:
                return 0;
        }
    }

    public static void display(double total){
        System.out.println("Your total is : $ " + total );
    }

}
