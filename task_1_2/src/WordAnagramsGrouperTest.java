import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordAnagramGrouperTest {

    @Test
    void shouldGroupWordsIntoAnagramGroups() {
        WordAnagramGrouper grouper = new WordAnagramGrouper();
        List<String> words = List.of("eat", "Tea", "tan", "ate", "Nat", "bat");
        List<List<String>> result = grouper.collectAndGroupAnagrams(words);
        assertEquals(3, result.size());
        assertTrue(result.contains(List.of("eat", "Tea", "ate")));
        assertTrue(result.contains(List.of("tan", "Nat")));
        assertTrue(result.contains(List.of("bat")));
    }

    @Test
    void shouldReturnEmptyListWhenInputIsEmpty() {
        WordAnagramGrouper grouper = new WordAnagramGrouper();
        List<List<String>> result = grouper.collectAndGroupAnagrams(List.of());
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnSingleGroupForSingleWord() {
        WordAnagramGrouper grouper = new WordAnagramGrouper();
        List<List<String>> result = grouper.collectAndGroupAnagrams(List.of("tea"));
        assertEquals(1, result.size());
        assertEquals(List.of("tea"), result.getFirst());
    }

    @Test
    void shouldHandleCaseInsensitivity() {
        WordAnagramGrouper grouper = new WordAnagramGrouper();
        List<List<String>> result = grouper.collectAndGroupAnagrams(List.of("Tea", "eat", "ATE"));
        assertEquals(1, result.size());
        assertEquals(List.of("Tea", "eat", "ATE"), result.getFirst());
    }

    @Test
    void shouldPreserveOriginalOrderWithinGroups() {
        WordAnagramGrouper grouper = new WordAnagramGrouper();
        List<List<String>> result = grouper.collectAndGroupAnagrams(List.of("eat", "ate", "Tea"));
        assertEquals(List.of("eat", "ate", "Tea"), result.getFirst());
    }
}