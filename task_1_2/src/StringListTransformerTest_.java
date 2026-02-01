import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


class StringListTransformerTest {

    private final StringListTransformer transformer = new StringListTransformer();

    @Test
    void ShouldReverseEveryThirdElement() {
        List<String> input = List.of(
                "one", "two", "three",
                "four", "five", "six",
                "seven", "eight", "nine"
        );
        List<String> expected = List.of(
                "one", "two", "enin",
                "four", "five", "xis",
                "seven", "eight", "eerht"
        );
        assertEquals(expected, transformer.reverseEveryThird(input));
    }

    @Test
    void ShouldHandleEmptyStrings() {
        List<String> input = List.of("", "", "", "", "", "");
        List<String> expected = List.of("", "", "", "", "", "");
        assertEquals(expected, transformer.reverseEveryThird(input));
    }
    @Test void ShouldHandleListWhereAllElementsAreIdentical() {
        List<String> input = List.of("a", "a", "a", "a", "a", "a", "a", "a", "a");
        List<String> expected = List.of("a", "a", "a", "a", "a", "a", "a", "a", "a");
        assertEquals(expected, transformer.reverseEveryThird(input)); }

    @Test
    void ShouldHandleExactlyThreeElements() {
        List<String> input = List.of("a", "b", "c");
        List<String> expected = List.of("a", "b", "c");
        assertEquals(expected, transformer.reverseEveryThird(input));
    }

    @Test
    void ShouldReturnInputWhenListHasLessThanThreeElements() {
        List<String> input = List.of("apple", "banana");
        assertEquals(input, transformer.reverseEveryThird(input));
    }
}