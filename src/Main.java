import indexer.IndexBuilder;
import indexer.InvertedIndex;
import search.SearchService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        IndexBuilder builder = new IndexBuilder();
        InvertedIndex index = builder.build("documents");

        SearchService searchService = new SearchService(index);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter search word: ");
        String query = scanner.nextLine();

        searchService.search(query);
    }
}

