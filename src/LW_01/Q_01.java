package LW_01;

import java.util.Scanner;

public class Q_01 {
    public static void main(String[] args) {
        Scanner word = new Scanner(System.in);

        System.out.println("Enter odd length word : ");
        String oddWord = word.next();

        int middleIndex = oddWord.length() / 2;
        char middleChar = oddWord.charAt(middleIndex);

        System.out.println("Middle letter : " + middleChar);
    }
}
