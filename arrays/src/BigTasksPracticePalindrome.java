import com.sun.source.tree.WhileLoopTree;

import java.util.Scanner;

public class BigTasksPractice {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        getWord();
    }

    public static void getWord() {
        getName();
        String word;
        int counter = 1;
        do {
            System.out.print("Please enter a word: ");
            word = scanner.nextLine();
            if (getInputFiveAndSevenTimes(counter)) {
                return;
            }
            if (word.length() < 3 || word.length() > 15) {
                System.out.println("Wrong word, please try again.");
                counter++;
            }
        } while (word.length() < 3 || word.length() > 15);
        if (isPalindrome(word)) {
            System.out.println("The word is palindrome.");
        }else {
            System.out.println("The word is not palindrome.");
        }
        if (word.equals("racecar") || word.equals("madam")) {
            System.out.println("You are win!");
        }
        if (hasVowel(word)) {
            printVowelPercentage(word);
        }
    }
    public static void getName() {
        System.out.println("Please enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Welcome, " + name);
    }

    public static boolean getInputFiveAndSevenTimes(int counter) {
        if (counter == 5) {
            System.out.println("To many invalid attempts.\nThe given word must not be shorter than 3 characters and must not be longer than 15 characters.");
        }
        if (counter == 7) {
            System.out.println("Good bye!");
            return true;
        }
        return false;
    }

    public static boolean isPalindrome(String word) {
        String reversed = new StringBuilder(word).reverse().toString();
        return word.equalsIgnoreCase(reversed);
    }

    public static boolean hasVowel(String text) {
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) != -1) {
                System.out.println("The word contains a vowel.");
                return true;
            }
        }
        return false;
    }
    
    public static void printVowelPercentage(String word) {
        String vowels = "aeiouAEIOU";
        int vowelCount = 0;

        for (int i = 0; i < word.length(); i++) {
            if (vowels.indexOf(word.charAt(i)) != -1) {
                vowelCount++;
            }
        }
        double vowelPercentage = (double) vowelCount / word.length();
        int percentage = (int) (vowelPercentage * 100);
        System.out.println("Vowel percentage: " + percentage + "%");
    }
}
