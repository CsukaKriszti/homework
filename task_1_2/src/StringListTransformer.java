import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StringListTransformer {

    public List<String> reverseEveryThird(List<String> text) {
        if (text.size() < 3) {
            return text;
        }

        List<String> result = new ArrayList<>(text);
        List<String> reversedThirds = new ArrayList<>();

        for (int i = 2; i < text.size(); i += 3) {
            String original = text.get(i);
            StringBuilder sb = new StringBuilder();
            sb.append(original);
            sb.reverse();
            reversedThirds.add(sb.toString());
        }

        Collections.reverse(reversedThirds);
        for (int j = 0, i = 2; i < result.size(); i += 3, j++) {
            result.set(i, reversedThirds.get(j)); }
        return result;
    }
}