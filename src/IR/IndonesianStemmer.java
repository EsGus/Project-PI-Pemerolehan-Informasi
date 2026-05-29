package IR;

public class IndonesianStemmer {
    public String stem(String word) {
        word = word.toLowerCase().trim();

        if (word.endsWith("an") && word.length() > 4) {
            word = word.substring(0, word.length() - 2);
        } else if (word.endsWith("kan") && word.length() > 5) {
            word = word.substring(0, word.length() - 3);
        }

        if (word.startsWith("pem") && word.length() > 5) {
            word = word.substring(3);
        } else if (word.startsWith("mem") && word.length() > 5) {
            word = word.substring(3);
        } else if (word.startsWith("peng") && word.length() > 6) {
            word = word.substring(4);
        } else if (word.startsWith("ber") && word.length() > 5) {
            word = word.substring(3);
        } else if (word.startsWith("di") && word.length() > 4) {
            word = word.substring(2);
        }

        return word;
    }
}
