public class Node {
    private Sewa data;
    private Node next;

    public Node(Sewa data) {
        this.data = data;
        this.next = null;
    }

    public Sewa getData() { return data; }
    public Node getNext() { return next; }
    public void setNext(Node n) { next = n; }
}