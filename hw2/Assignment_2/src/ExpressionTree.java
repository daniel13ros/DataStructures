//written by daniel rosman 211765565 , michael markovsky 322595489

import java.util.Stack;

public class ExpressionTree {

    /**
     * Creates an expression tree from a postfix expression.
     *
     * @param postfix the postfix expression
     * @return the root node of the expression tree
     */
    public Node createExprTreePostfix(String postfix) {
        Stack<Node> stack = new Stack<>();
        String[] tokens = postfix.trim().split("\\s+");
        for (String t : tokens) {
            if (!isOperator(t)) {
                Node node = new Node(t);
                stack.push(node);
            } else if (isOperator(t)) {
                Node right = stack.pop();
                Node left = stack.pop();
                Node node = new Node(t, left, right);
                stack.push(node);
            }
        }
        return stack.pop();
    }

    // Helper method to check if a token is an operator

    /**
     * Checks if a token is an operator.
     *
     * @param token the token to check
     * @return true if the token is an operator, false otherwise
     */
    public boolean isOperator(String token) {
        return "+-*/^".contains(token);
    }

    /**
     * Performs an in-order traversal of the expression tree.
     *
     * @param node the root node of the expression tree
     * @return
     */
    public void inOrder(Node node) {
        if (node != null) {
            if (isOperator(node.value)) {
                System.out.print("( ");
            }
            inOrder(node.left);
            System.out.print(node.value + " ");
            inOrder(node.right);
            if (isOperator(node.value)) {
                System.out.print(" )");
            }
        }
    }

    /**
     * Performs a pre-order traversal of the expression tree.
     *
     * @param node the root node of the expression tree
     */
    public void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.value+" ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    /**
     * Performs a post-order traversal of the expression tree.
     *
     * @param node the root node of the expression tree
     */
    public void postOrder(Node node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.print(node.value+" ");
        }
    }

    /**
     * Evaluates the expression tree.
     *
     * @param node the root node of the expression tree
     * @return the evaluated result
     * @throws ArithmeticException      if division by zero occurs
     * @throws IllegalArgumentException if an invalid operator is encountered or if operands are missing
     */
    public int evaluateExpression(Node node) {
        if (node == null) return 0;
        if (!isOperator(node.value)) {
            return Integer.parseInt(node.value);
        }
        int left = evaluateExpression(node.left);
        int right = evaluateExpression(node.right);

        switch (node.value) {
            case "+":
                return left + right;
            case "-":
                return left - right;
            case "*":
                return left * right;
            case "/":
                if (right == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                return left / right;
            case "^":
                return (int)Math.pow(left, right);
            default:
                throw new IllegalArgumentException("Invalid operator: "+ node.value);
        }
    }
}




