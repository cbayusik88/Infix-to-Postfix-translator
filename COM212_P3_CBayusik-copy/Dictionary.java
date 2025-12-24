import java.util.*;
public class Dictionary 
{
    // The Binary Search Tree used to store the dictionary entries
    BSTree BST;

    // Constructor to initialize the Dictionary
    public Dictionary() 
    {
        BST = new BSTree();
    }

    public void command(String cmd) 
    {
        // Tokenize the command to extract the operation and its arguments
        StringTokenizer tokenizer = new StringTokenizer(cmd);
        if (!tokenizer.hasMoreTokens()) 
        {
            System.out.println("No command found.");
            return;
        }

        String commandType = tokenizer.nextToken();
        commandType.toLowerCase(); // Normalize command to lowercase for consistency

        // Handle the insert command
        if (commandType.equals("insert")) 
        {
            if (tokenizer.hasMoreTokens()) 
            {
                String key = tokenizer.nextToken(); // The word to insert
                if (tokenizer.hasMoreTokens()) 
                {
                    // Capture the remaining text as the definition
                    String value = tokenizer.nextToken("").trim();
                    insert(key, value);
                } 
                else 
                {
                    System.out.println("Missing definition for insert command.");
                }
            } 
            else 
            {
                System.out.println("Missing key and definition for insert command.");
            }
        }
        // Handle the search command
        else if (commandType.equals("search")) 
        {
            if (tokenizer.hasMoreTokens()) 
            {
                String key = tokenizer.nextToken(); // The word to search for
                search(key);
            } 
            else 
            {
                System.out.println("Missing key for search command.");
            }
        }
        // Handle the 'print' command
        else if (commandType.equals("print")) 
        {
            printDic(BSTree.root); // Print the entire dictionary in sorted order
        }
    }

    //inserts a new word into the BST
    public void insert(String key, String value) 
    {
        BST.insert(BST.root, key, value);
        System.out.println("Inserted (" + key + ": " + value + ") into dictionary.");
    }

    //searches for a word in the BST
    public void search(String key) 
    {
        BSTNode result = BST.search(BST.root, key);
        if (result != null) 
        {
            System.out.println(key + ": " + result.definition);
        } 
        else 
        {
            System.out.println("Word not found: " + key);
        }
    }

    public void printDic(BSTNode v) 
    {
        if (v != null) 
        {
            // Traverse left subtree
            printDic(v.left());
            // Print current node's key and definition
            System.out.println(v.key() + ": " + v.definition);
            // Traverse right subtree
            printDic(v.right());
        }
    }
}

