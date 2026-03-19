package indexer;

import crawler.DocumentCrawler;
import parser.TextParser;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class IndexBuilder {

    private InvertedIndex index = new InvertedIndex();

    public InvertedIndex build(String documentsPath) throws Exception {

        DocumentCrawler crawler = new DocumentCrawler();
        TextParser parser = new TextParser();

        List<File> files = crawler.crawl(documentsPath);

        for (File file : files) {
            String content = Files.readString(file.toPath());

            for (String word : parser.parse(content)) {
                index.add(word, file.getName());
            }
        }

        return index;
    }
}

