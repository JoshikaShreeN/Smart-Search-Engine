package crawler;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DocumentCrawler {

    public List<File> crawl(String folderPath) {

        List<File> filesList = new ArrayList<>();
        File folder = new File(folderPath);

        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();

            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        filesList.add(file);
                    }
                }
            }
        }

        return filesList;
    }
}

