package indexer;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class InvertedIndex {

    private Map<String, Set<String>> index = new HashMap<>();

    public void add(String word, String document) {
        index.putIfAbsent(word, new java.util.HashSet<>());
        index.get(word).add(document);
    }

    public Set<String> search(String word) {
        return index.getOrDefault(word, new java.util.HashSet<>());
    }
}

