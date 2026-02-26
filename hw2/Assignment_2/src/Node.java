//written by daniel rosman 211765565 , michael markovsky 322595489
public class Node {
    String value;
    Node left, right;

    Node(String value) {
        this.value = value;
        this.left = this.right = null;
    }

    Node(String value, Node left, Node right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
