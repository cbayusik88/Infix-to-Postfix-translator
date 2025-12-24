import java.util.*;
public class BTree
{
    BTNode root;
    int size;

    public BTree()
    {
        this.root = null;
        this.size = 0;

    }

    public int size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return size == 0;
    }

    public BTNode getRoot() 
    {
        return root;
    }

    public BTNode addRoot(String element) 
    {
        if (root == null) 
        {
            root = new BTNode(element);
            size++;
            return root;
        }
        System.out.println("Invalid command, root already exists");
        return root;
    }
    
    public static List<String> postorderTraversal(BTNode v, List<String> result) 
    {
        if (v != null) 
        {
            postorderTraversal(v.left, result);
            postorderTraversal(v.right, result);
            result.add(v.element);
        }
        return result;
    }

}