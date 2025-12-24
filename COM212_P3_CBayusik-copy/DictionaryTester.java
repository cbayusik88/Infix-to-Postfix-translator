public class DictionaryTester {
    public static void main(String[] args) 
    {
        Dictionary dictionary = new Dictionary();

        // Insert some words and their definitions
        dictionary.command("insert apple A fruit that grows on trees.");
        dictionary.command("insert banana A long, yellow fruit.");
        dictionary.command("insert cherry A small, red, sweet fruit.");
        dictionary.command("insert cantalope A sweet fruit often dried, grows on palm trees.");
        dictionary.command("insert watermelon A small, red, sweet fruit.");
        dictionary.command("insert papaya A small, red, sweet fruit.");
        dictionary.command("insert cumquat A small, red, sweet fruit.");
        dictionary.command("insert starfruit A small, red, sweet fruit.");
        
        // Search for words
        dictionary.command("search apple");  // Should print: apple: A fruit that grows on trees.
        dictionary.command("search banana"); // Should print: banana: A long, yellow fruit.
        dictionary.command("search grape");  // Should print: Word not found: grape

        // Print the dictionary in sorted order
        System.out.println("Dictionary contents:");
        dictionary.command("print");
        
        
    }
}