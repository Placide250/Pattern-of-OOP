import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        SearchService service = new SearchService();

        List<String> docs = Arrays.asList(
                "abc-2024",
                "pay-2023",
                "xyz-2020"
        );

        System.out.println("Original: " + docs);

        System.out.println("Sort by date:");
        System.out.println(service.search(docs, "date"));

        System.out.println("Sort by tag:");
        System.out.println(service.search(docs, "tag"));

        System.out.println("Sort alphabetically:");
        System.out.println(service.search(docs, "alphabetical"));

        try {
            System.out.println(service.search(docs, "unknown"));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
