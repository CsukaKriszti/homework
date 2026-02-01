package task2;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {

    public static char findMajorityElement(String input) {

        int n = input.length();
        Map<Character, Integer> countMap = new HashMap<>();

        for (char c : input.toCharArray()) {
            if (countMap.containsKey(c)) {
                countMap.put(c, countMap.get(c) + 1);
            } else {
                countMap.put(c, 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() > n / 2) {
                return entry.getKey();
            }
        }

        throw new NoMajorityFoundException("No majority element");
    }
}