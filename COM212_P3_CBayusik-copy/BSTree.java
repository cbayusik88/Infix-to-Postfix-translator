public class BSTree
{
    int size;
    static BSTNode root;

    public int size()
    {
        return size;
    }
    
    public boolean isEmpty()
    {
        return size == 0;
    }

    public void insert(BSTNode v, String key, String value) 
    {
        if(root == null)
        {
            root = new BSTNode(key, value, null);
            size++;
        }
        else
        {
            if(key.compareTo(v.key())<0)
            {
                if(v.left == null)
                {
                    v.left = new BSTNode(key, value, v);
                    size++;
                }
                else
                {
                    insert(v.left, key, value);
                }
            }
            else if(key.compareTo(v.key())>0)
            {
                if(v.right == null)
                {
                    v.right = new BSTNode(key, value, v);
                    size++;
                }
                else
                {
                    insert(v.right, key, value);
                }
            }
        }
    }
    
    public BSTNode search(BSTNode v, String key)
    {
        if(v == null || key.equals(v.key()))
        {
            return v;
        }
        if(key.compareTo(v.key()) < 0)
        {
            return search(v.left, key);
        }
        else
        {
            return search(v.right, key);
        }
        
    }
    
}