package by.andd3dfx.searchapp.search;

import by.andd3dfx.searchapp.search.model.SearchResultItem;
import org.jsoup.Jsoup;
import org.junit.Test;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class SearchHelperTest {

    private static final String SEARCH_RESULTS_HTML = """
            <html><body>
            <div class="result">
                <h2 class="result__title">First result</h2>
                <a class="result__url" href="https://example.com/one">example.com/one</a>
            </div>
            <div class="result">
                <h2 class="result__title">Second result</h2>
                <a class="result__url" href="https://example.com/two">example.com/two</a>
            </div>
            <div class="result">
                <h2 class="result__title">Non-http result</h2>
                <a class="result__url" href="mailto:test@example.com">test@example.com</a>
            </div>
            </body></html>
            """;

    @Test
    public void searchReturnsRequestedNumberOfResults() {
        SearchHelper searchHelper = new SearchHelper(url -> Jsoup.parse(SEARCH_RESULTS_HTML));

        List<SearchResultItem> result = searchHelper.search("Andrei Punko", 2);

        assertThat(result.size(), is(2));
        assertThat(result.get(0).getUrl(), is("https://example.com/one"));
        assertThat(result.get(0).getTitle(), is("First result"));
        assertThat(result.get(1).getUrl(), is("https://example.com/two"));
        assertThat(result.get(1).getTitle(), is("Second result"));
    }

    @Test
    public void searchSkipsNonHttpUrls() {
        SearchHelper searchHelper = new SearchHelper(url -> Jsoup.parse(SEARCH_RESULTS_HTML));

        List<SearchResultItem> result = searchHelper.search("Andrei Punko", 10);

        assertThat(result.size(), is(2));
        assertThat(result.get(1).getUrl(), is("https://example.com/two"));
    }

    @Test
    public void searchBuildsDuckDuckGoUrl() {
        AtomicReference<String> requestedUrl = new AtomicReference<>();
        SearchHelper searchHelper = new SearchHelper(url -> {
            requestedUrl.set(url);
            return Jsoup.parse(SEARCH_RESULTS_HTML);
        });

        searchHelper.search("Andrei Punko", 10);

        assertThat(requestedUrl.get(), is("https://html.duckduckgo.com/html/?q=Andrei+Punko"));
    }

    @Test
    public void searchReturnsEmptyListWhenFetchFails() {
        SearchHelper searchHelper = new SearchHelper(url -> {
            throw new IOException("Fetch failed");
        });

        List<SearchResultItem> result = searchHelper.search("Andrei Punko", 10);

        assertThat(result.isEmpty(), is(true));
    }
}
