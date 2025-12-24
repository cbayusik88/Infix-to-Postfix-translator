import java.util.*;

public class TransTester 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Infix2Postfix translator = new Infix2Postfix();
        System.out.println("Enter infix expressions with spaces (type 'quit' to exit):");
        while (true) 
        {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("quit")) 
            {
                System.out.println("Have a nice day!");
                break;
            }
            BTNode root = translator.buildTree(input);
            String postfix = translator.generatePostfix(root);
            System.out.println("Postfix: " + postfix);
        }
    }
}