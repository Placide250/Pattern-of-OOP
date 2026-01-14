import java.util.List;

public class DateSearchStrategy implements SearchStrategy {

    @Override
    public void search(List<String> items) {
        items.sort((a, b) -> extractDate(a).compareTo(extractDate(b)));
        System.out.println("Searching by date: " + items);
    }

    private String extractDate(String text) {
        return text.substring(text.lastIndexOf("-") + 1);
    }
}
