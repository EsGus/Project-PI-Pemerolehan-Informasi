package IR;

public class TextPreprocessor {
    private StopWord stopWordFilter;
    private IndonesianStemmer stemmer;

    public TextPreprocessor() {
        this.stopWordFilter = new StopWord();
        this.stemmer = new IndonesianStemmer();
    }

    public String preprocess(String token) {
        token = token.toLowerCase().replaceAll("[^a-zA-Z0-9]", "").trim();

        if (stopWordFilter.isStopWord(token) || token.isEmpty()) {
            return null;
        }

        return stemmer.stem(token);
    }
}
