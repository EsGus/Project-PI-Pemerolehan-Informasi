package IR;

import java.util.*;

public class InvertedIndex {
    private Map<String, LinkedList<PostingList>> index;

    public InvertedIndex() {
        index = new HashMap<>();
    }

    public void addTerm(String term, String docId) {
        if (term == null || term.isEmpty()) return;

        if (!index.containsKey(term)) {
            index.put(term, new LinkedList<>());
        }

        LinkedList<PostingList> postingList = index.get(term);
        ListIterator<PostingList> iterator = postingList.listIterator();

        while (iterator.hasNext()) {
            PostingList current = iterator.next();
            if (current.docId.equals(docId)) {
                current.termFrequency++;
                return;
            }
            if (current.docId.compareTo(docId) > 0) {
                iterator.previous();
                iterator.add(new PostingList(docId));
                return;
            }
        }
        postingList.add(new PostingList(docId));
    }

    public LinkedList<PostingList> search(String term) {
        return index.get(term);
    }

    public void printIndex() {
        for (Map.Entry<String, LinkedList<PostingList>> entry : index.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
