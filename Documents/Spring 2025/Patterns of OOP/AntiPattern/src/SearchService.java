import java.util.*;

public class SearchService {

    public List<String> search(List<String> items, String type) {

        if (type.equalsIgnoreCase("date")) {
            items.sort((a, b) -> extractDate(a).compareTo(extractDate(b)));
            return items;
        }
        else if (type.equalsIgnoreCase("tag")) {
            items.sort((a, b) -> extractTag(a).compareTo(extractTag(b)));
            return items;
        }
        else if (type.equalsIgnoreCase("alphabetical")) {
            Collections.sort(items);
            return items;
        }
        else {
            throw new IllegalArgumentException("Unknown search type: " + type);
        }
    }
    private String extractDate(String text) {
        return text.substring(text.lastIndexOf("-") + 1);
    }

    private String extractTag(String text) {
        return text.substring(0, 3);
    }
}
