package OnlineExam;
import java.io.Serializable;

public class QuestionList implements Serializable {
    private Node head;
    private int size;

    public QuestionList() {
        this.head = null;
        this.size = 0;
    }

    public Node getHead() { return head; }
    public int getSize(){ return size; }

    public void insertAtEnd(Question q){
        Node newquestion = new Node(q);
        if(head == null){
            head = newquestion;
        } else {
            Node current = head;
            while(current.getNext() != null){
                current = current.getNext();
            }
            current.setNext(newquestion);
        }
        size++;
    }
    
    // NEW HELPER: Get question by Index (Needed for Editor Navigation)
    public Question getQuestionAt(int index) {
        if (index < 0 || index >= size) return null;
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getData();
    }
    
    // NEW HELPER: Update question at Index
    // Since it's a reference type, modifying the object returned by getQuestionAt is usually enough,
    // but this structure ensures we find the node.
}
