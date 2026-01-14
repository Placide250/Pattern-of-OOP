import java.util.List;

public class TagSearchStrategy implements SearchStrategy {

    @Override
    public void search(List<String> items) {
        items.sort((a, b) -> extractTag(a).compareTo(extractTag(b)));
        System.out.println("Searching by tag: " + items);
    }

    private String extractTag(String text) {
        return text.substring(0, 3);
    }
}
