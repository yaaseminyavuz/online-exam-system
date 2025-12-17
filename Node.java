package OnlineExam;
import java.io.Serializable;

public class Node implements Serializable {
    private Question data;
    private Node next;

    public Node(Question q){
        this.data = q;
        this.next = null;
    }
    public Question getData() { return data; }
    public Node getNext(){ return next; }
    public void setNext(Node next) { this.next = next; }
}
