package task1;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 1, 1, 2, 2, -2, -2, 3, 3);

        System.out.println(numbers);
        System.out.println(RemoveDuplicates.removeDuplicates(numbers));
    }
}
