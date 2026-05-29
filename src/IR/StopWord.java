package IR;

import java.util.*;

public class StopWord {
    private Set<String> stopWords;

    public StopWord() {
        stopWords = new HashSet<>();
        String[] words = {"dan", "yang", "di", "ke", "dari", "adalah", "itu", "pada", "dengan", "untuk", "sangat"};
        for (String w : words) {
            stopWords.add(w);
        }
    }

    public boolean isStopWord(String word) {
        return stopWords.contains(word.toLowerCase().trim());
    }
}
