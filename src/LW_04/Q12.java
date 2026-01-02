package LW_04;

import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        System.out.print("Select the word to replace: ");
        String oldWord = sc.nextLine();

        System.out.print("Enter the replacement word: ");
        String newWord = sc.nextLine();

        String updatedSentence = sentence.replaceAll("\\b" + oldWord + "\\b", newWord);

        System.out.println("\nUpdated Sentence:");
        System.out.println(updatedSentence);

        sc.close();
    }
}

