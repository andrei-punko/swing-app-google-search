package by.andd3dfx.searchapp.search;

import org.jsoup.nodes.Document;

import java.io.IOException;

@FunctionalInterface
public interface DocumentFetcher {

    Document fetch(String url) throws IOException;
}
