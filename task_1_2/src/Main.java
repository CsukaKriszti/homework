import java.util.List;

public class Main {
    public static void main(String[] args) {
        StringListTransformer transformer = new StringListTransformer();
        List<String> input = List.of( "apple", "banana", "cherry", "orange", "pear", "grape", "melon", "kiwi", "mango" );
        List<String> output = transformer.reverseEveryThird(input); System.out.println(output);

        WordAnagramGrouper grouper = new WordAnagramGrouper();
        List<String> words = List.of("eat", "Tea", "tan", "ate", "Nat", "bat");
        List<List<String>> grouped = grouper.collectAndGroupAnagrams(words);
        System.out.println(grouped);
    }
}