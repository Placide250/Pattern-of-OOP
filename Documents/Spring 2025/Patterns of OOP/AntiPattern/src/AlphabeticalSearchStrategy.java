import java.util.Collections;
import java.util.List;

public class AlphabeticalSearchStrategy implements SearchStrategy {

    @Override
    public void search(List<String> items) {
        Collections.sort(items);
        System.out.println("Searching alphabetically: " + items);
    }
}
