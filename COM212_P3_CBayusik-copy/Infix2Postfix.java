import java.util.*;

public class Infix2Postfix 
{
    BTree BTree = new BTree();
    Stack<BTNode> numbers = new Stack<>();
    Stack<String> operators = new Stack<>();

    public BTNode buildTree(String infix) 
    {
        String[] tokens = infix.split(" ");
        int openParenCount = 0;
        int closeParenCount = 0;
        for (String current : tokens) 
        {
            if (current.equals("(")) 
            {
                operators.push(current);
                openParenCount++;
            } 
            else if (current.equals(")")) 
            {
                closeParenCount++;
                while (!operators.isEmpty() && !operators.peek().equals("(")) 
                {
                    processOperator();
                }
                operators.pop(); // Remove the "("
            } 
            else if ("+-*/".contains(current)) 
            {
                operators.push(current);
            } 
            else if (isNumber(current)) 
            {
                numbers.push(new BTNode(current));
            } 
        }
        while (!operators.isEmpty()) 
        {
            processOperator();
        }
        return numbers.pop(); // The final tree root
    }

    private void processOperator() 
    {
        if (numbers.size() < 2) 
        {
            throw new IllegalStateException("Not enough operands for operator.");
        }
        String operator = operators.pop();
        BTNode rightNode = numbers.pop();
        BTNode leftNode = numbers.pop();
        BTNode operatorNode = new BTNode(operator);
        operatorNode.left = leftNode;
        operatorNode.right = rightNode;
        numbers.push(operatorNode);
    }

    private boolean isNumber(String str) 
    {
        try 
        {
            Double.parseDouble(str);
            return true;
        } 
        catch (NumberFormatException e) 
        {
            return false;
        }
    }

    public String generatePostfix(BTNode root) 
    {
        List<String> result = new ArrayList<>();
        postorderTraversal(root, result);
        return String.join(" ", result);
    }

    private void postorderTraversal(BTNode node, List<String> result) 
    {
        if (node != null) 
        {
            postorderTraversal(node.left, result);
            postorderTraversal(node.right, result);
            result.add(node.element);
        }
    }

    public int countNodes(BTNode root) 
    {
        if (root == null) 
        {
            return 0;
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}
