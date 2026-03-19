package parser;

import java.util.ArrayList;
import java.util.List;

public class TextParser {

    public List<String> parse(String text) {

        List<String> words = new ArrayList<>();

        text = text.toLowerCase();
        String[] tokens = text.split("\\W+");

        for (String token : tokens) {
            if (!token.isEmpty()) {
                words.add(token);
            }
        }

        return words;
    }
}

