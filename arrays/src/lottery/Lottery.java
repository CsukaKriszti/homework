package lotto;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Lottery {
    public static Set<Integer> getNumbersFromConsole() {
        System.out.println("Please enter 5 numbers:");
        Set<Integer> numbersFromConsole = new HashSet<>();
        Scanner scanner = new Scanner(System.in);

        while (numbersFromConsole.size() < 5) {
            try {
                int number = Integer.parseInt(scanner.nextLine());
                numbersFromConsole.add(number);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        return numbersFromConsole;

    }
}
