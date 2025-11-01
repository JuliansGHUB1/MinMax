import java.lang.Integer;
public class Node{
    public Integer score = null;
    public Node leftChild = null;
    public Node rightChild = null;

    // Constructor for convenience
    public Node(Node left, Node right){
        this.leftChild = left;
        this.rightChild = right;
    }
}