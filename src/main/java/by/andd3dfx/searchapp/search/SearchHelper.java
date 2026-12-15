package by.andd3dfx.searchapp.search;

import by.andd3dfx.searchapp.search.model.SearchResultItem;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class SearchHelper {

    private final DocumentFetcher documentFetcher;

    public SearchHelper() {
        this(new JsoupDocumentFetcher());
    }

    SearchHelper(DocumentFetcher documentFetcher) {
        this.documentFetcher = documentFetcher;
    }

    /**
     * For search implementation next link was useful:
     */
    public List<SearchResultItem> search(String query, int maxResults) {
        try {
            String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);
            String url = String.format("https://html.duckduckgo.com/html/?q=%s", encodedQuery);

            Document doc = documentFetcher.fetch(url);

            // DuckDuckGo в HTML использует класс "result__url" для ссылок
            Elements links = doc.select("a.result__url");
            Elements titles = doc.select("h2.result__title");
            List<SearchResultItem> results = new ArrayList<>();

            int resultsCount = Math.min(Math.min(links.size(), titles.size()), maxResults);
            for (int i = 0; i < resultsCount; i++) {
                String href = links.get(i).absUrl("href");
                String title = titles.get(i).text();
                if (!href.isEmpty() && href.startsWith("http")) {
                    results.add(new SearchResultItem(href, title));
                }
            }
            return results;
        } catch (Exception e) {
            log.warn("Search failed for query: {}", query, e);
            return List.of();
        }
    }
}
