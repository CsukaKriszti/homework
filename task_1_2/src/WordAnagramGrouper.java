import java.util.*;

public class WordAnagramGrouper {

    public List<List<String>> collectAndGroupAnagrams(List<String> words) {
        Map<Map<Character, Integer>, List<String>> groups = new LinkedHashMap<>();

        for (String word : words) {
            Map<Character, Integer> characterCounts = new TreeMap<>();

            for (char c : word.toLowerCase().toCharArray()) {
                Integer count = characterCounts.get(c);
                if (count == null) {
                    characterCounts.put(c, 1);
                } else {
                    characterCounts.put(c, count + 1);
                }
            }
            List<String> group = groups.get(characterCounts);
            if (group == null) {
                group = new ArrayList<>();
                groups.put(characterCounts, group);
            }
            group.add(word);
        }

        return new ArrayList<>(groups.values());
    }
}