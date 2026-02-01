package task1;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicatesTest {

    @Test
    void shouldRemoveDuplicatesAndPreserveOrder() {
        List<Integer> input = Arrays.asList(1, 2, 2, 3, 1);
        List<Integer> expected = Arrays.asList(1, 2, 3);
        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void shouldReturnSameListWhenAllUnique() {
        List<Integer> input = Arrays.asList(10, 20, 30);
        assertEquals(input, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void shouldReturnSingleElementWhenAllIdentical() {
        List<Integer> input = Arrays.asList(1, 1, 1, 1);
        List<Integer> expected = Arrays.asList(1);
        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void shouldHandleNegativeNumbersCorrectly() {
        List<Integer> input = Arrays.asList(-1, -2, -1, -3);
        List<Integer> expected = Arrays.asList(-1, -2, -3);
        assertEquals(expected, RemoveDuplicates.removeDuplicates(input));
    }

    @Test
    void shouldReturnEmptyListWhenInputIsEmpty() {
        List<Integer> input = Collections.emptyList();
        assertTrue(RemoveDuplicates.removeDuplicates(input).isEmpty());
    }

}

