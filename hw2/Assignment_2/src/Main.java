//written by daniel rosman 211765565 , michael markovsky 322595489
public class Main {

    public static void main(String[] args) {
        ExpressionTree et = new ExpressionTree();
        String postfix = "4 3 7 * + 5 3 4 + / - 6 +";  // Replace with your input

        Node root = et.createExprTreePostfix(postfix);

        System.out.print("In-order: ");
        et.inOrder(root);
        System.out.println();

        System.out.print("Pre-order: ");
        et.preOrder(root);
        System.out.println();

        System.out.print("Post-order: ");
        et.postOrder(root);
        System.out.println();

        System.out.println("Evaluated Result: " + et.evaluateExpression(root));
    }
}