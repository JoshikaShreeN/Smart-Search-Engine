package search;

import indexer.InvertedIndex;

import java.util.Set;

public class SearchService {

    private InvertedIndex index;

    public SearchService(InvertedIndex index) {
        this.index = index;
    }

    public void search(String query) {

        Set<String> results = index.search(query.toLowerCase());

        if (results.isEmpty()) {
            System.out.println("No documents found");
        } else {
            System.out.println("Found in:");
            for (String doc : results) {
                System.out.println(doc);
            }
        }
    }
}

