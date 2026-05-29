package IR;

import java.io.*;
import java.util.*;

public class SearchEngine {
    private InvertedIndex invertedIndex;
    private TextPreprocessor preprocessor;
    private final String PATH_KOLEKSI = "Koleksi";

    public SearchEngine(InvertedIndex index) {
        this.invertedIndex = index;
        this.preprocessor = new TextPreprocessor();
    }

    public void search(String query) {
        String[] rawKeywords = query.split("\\s+");
        List<String> cleanKeywords = new ArrayList<>();

        for (String raw : rawKeywords) {
            String clean = preprocessor.preprocess(raw);
            if (clean != null) {
                cleanKeywords.add(clean);
            }
        }

        System.out.println("\n=================================================");
        System.out.println("Hasil Pencarian untuk: \"" + query + "\"");
        System.out.println("Kata kunci terproses: " + cleanKeywords);
        System.out.println("=================================================");
        System.out.println("(Tips: Tekan 'Ctrl + Klik' pada link file untuk membuka dokumen)");
        System.out.println("-------------------------------------------------");

        if (cleanKeywords.isEmpty()) {
            System.out.println("Kata kunci tidak valid (hanya mengandung kata stopword).");
            return;
        }

        if (cleanKeywords.size() == 1) {
            // Pencarian Satu Kata Kunci
            LinkedList<PostingList> results = invertedIndex.search(cleanKeywords.get(0));
            if (results == null || results.isEmpty()) {
                System.out.println("Dokumen tidak ditemukan.");
            } else {
                for (PostingList p : results) {
                    printClickableLink(p.docId, "TF: " + p.termFrequency);
                }
            }
        } else {
            Map<String, Integer> docScores = new HashMap<>();
            boolean firstKeyword = true;

            for (String keyword : cleanKeywords) {
                LinkedList<PostingList> postings = invertedIndex.search(keyword);
                if (postings == null) {
                    docScores.clear();
                    break;
                }

                Map<String, Integer> currentKeywordDocs = new HashMap<>();
                for (PostingList p : postings) {
                    currentKeywordDocs.put(p.docId, p.termFrequency);
                }

                if (firstKeyword) {
                    docScores.putAll(currentKeywordDocs);
                    firstKeyword = false;
                } else {
                    docScores.keySet().retainAll(currentKeywordDocs.keySet());
                    for (String docId : docScores.keySet()) {
                        docScores.put(docId, docScores.get(docId) + currentKeywordDocs.get(docId));
                    }
                }
            }

            if (docScores.isEmpty()) {
                System.out.println("Dokumen yang mengandung seluruh kata kunci tersebut TIDAK ditemukan.");
            } else {
                List<Map.Entry<String, Integer>> sortedResults = new ArrayList<>(docScores.entrySet());
                sortedResults.sort((a, b) -> b.getValue().compareTo(a.getValue()));

                for (Map.Entry<String, Integer> entry : sortedResults) {
                    printClickableLink(entry.getKey(), "Total Akumulasi TF: " + entry.getValue());
                }
            }
        }
    }

    private void printClickableLink(String docId, String infoSkor) {
        File file = new File(PATH_KOLEKSI + File.separator + docId);
        String absolutePath = file.getAbsolutePath();
        System.out.println("- " + absolutePath + " (" + infoSkor + ")");
    }
}
