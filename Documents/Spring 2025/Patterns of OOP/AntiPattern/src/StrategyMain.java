import java.util.Arrays;
import java.util.List;

public class StrategyMain {

    public static void main(String[] args) {

        List<String> docs = Arrays.asList(
                "abc-2024",
                "pay-2023",
                "xyz-2020"
        );

        SearchContext context = new SearchContext();

        context.setStrategy(new DateSearchStrategy());
        context.executeStrategy(docs);

        context.setStrategy(new AlphabeticalSearchStrategy());
        context.executeStrategy(docs);

        context.setStrategy(new TagSearchStrategy());
        context.executeStrategy(docs);

    }
}
