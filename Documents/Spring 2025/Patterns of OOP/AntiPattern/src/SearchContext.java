import java.util.List;

public class SearchContext {

    private SearchStrategy strategy;

    public void setStrategy(SearchStrategy strategy) {
        this.strategy = strategy;
    }

    public void executeStrategy(List<String> items) {
        strategy.search(items);
    }
}
