package task1;

import java.util.*;
import java.util.stream.Collectors;

public class RemoveDuplicates {

    public static List<Integer> removeDuplicates(List<Integer> input) {
        return input.stream()
                .distinct()
                .collect(Collectors.toList());
    }
}