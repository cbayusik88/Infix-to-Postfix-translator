public class BSTNode
{
    BSTNode parent;
    BSTNode right;
    BSTNode left;
    String word;
    String definition;
    public BSTNode(String key, String value, BSTNode parent)
    {
        this.word = key;
        this.definition = value;
        this.left = null;
        this.right = null;
        this.parent = parent;
    }
    
    public boolean child(BSTNode v)
    {
        if(v.right!=null||v.left!=null)
        {
            return true;
        }
        return false;
    }
    
    public String key()
    {
        return word;
    }
    
    public BSTNode left()
    {
        return left;
    }
    
    public BSTNode right()
    {
        return right;
    }
}