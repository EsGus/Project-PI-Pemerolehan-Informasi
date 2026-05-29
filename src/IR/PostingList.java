package IR;

public class PostingList implements Comparable<PostingList> {
    public String docId;
    public int termFrequency;

    public PostingList(String docId) {
        this.docId = docId;
        this.termFrequency = 1;
    }

    @Override
    public int compareTo(PostingList o) {
        return this.docId.compareTo(o.docId);
    }

    @Override
    public String toString() {
        return "[" + docId + ", tf: " + termFrequency + "]";
    }
}
