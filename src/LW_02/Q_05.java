package LW_02;

import java.util.Scanner;
import java.util.StringTokenizer;

public class Q_05 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        input = input.toLowerCase();
        input = input.replaceAll("[^a-z ]", "");

        StringTokenizer tokenizer = new StringTokenizer(input);
        String original = "";

        while (tokenizer.hasMoreTokens()) {
            original += tokenizer.nextToken();
        }

        String reversed = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }

        if (original.equals(reversed)) {
            System.out.println("The sentence is a palindrome.");
        } else {
            System.out.println("The sentence is NOT a palindrome.");
        }
    }
}
