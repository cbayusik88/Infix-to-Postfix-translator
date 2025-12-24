public class BTNode 
{
    String element;
    BTNode parent;
    BTNode left;
    BTNode right;

    public BTNode(String element) 
    {
        this.element = element;
        this.parent = null;
        this.left = null;
        this.right = null;
    }
    
}