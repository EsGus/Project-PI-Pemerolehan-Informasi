package IR;

import java.util.*;

public class Indexer {
    private InvertedIndex index;
    private TextPreprocessor preprocessor;

    public Indexer(InvertedIndex index) {
        this.index = index;
        this.preprocessor = new TextPreprocessor();
    }

    public void createIndex(Map<String, String> corpus) {
        for (Map.Entry<String, String> document : corpus.entrySet()) {
            String docId = document.getKey();
            String[] tokens = document.getValue().split("\\s+");

            for (String token : tokens) {
                String cleanTerm = preprocessor.preprocess(token);
                if (cleanTerm != null) {
                    index.addTerm(cleanTerm, docId);
                }
            }
        }
    }
}
