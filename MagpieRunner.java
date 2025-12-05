import java.util.Scanner;

public class MagpieRunner {
   public static void main(String[] args) {
      Magpie maggie = new Magpie();
      Scanner in = new Scanner(System.in);
      
      System.out.println(maggie.getGreeting());
      
      System.out.println("Testing with initial statements:");
      System.out.println("Statement: My mother and I talked last night.");
      System.out.println("Response: " + maggie.getResponse("My mother and I talked last night."));
      System.out.println();
      
      System.out.println("Statement: I said no!");
      System.out.println("Response: " + maggie.getResponse("I said no!"));
      System.out.println();
      
      System.out.println("Statement: The weather is nice.");
      System.out.println("Response: " + maggie.getResponse("The weather is nice."));
      System.out.println();
      
      System.out.println("Statement: Do you know my brother?");
      System.out.println("Response: " + maggie.getResponse("Do you know my brother?"));
      System.out.println();
      
      System.out.println("Testing new features:");
      System.out.println("Statement: I have a dog named Spot.");
      System.out.println("Response: " + maggie.getResponse("I have a dog named Spot."));
      System.out.println();
      
      System.out.println("Statement: My cat Mittens is cute.");
      System.out.println("Response: " + maggie.getResponse("My cat Mittens is cute."));
      System.out.println();
      
      System.out.println("Statement: Mr. Smith teaches math.");
      System.out.println("Response: " + maggie.getResponse("Mr. Smith teaches math."));
      System.out.println();
      
      System.out.println("Statement: ");
      System.out.println("Response: " + maggie.getResponse(""));
      System.out.println();
      
      System.out.println("Statement:   ");
      System.out.println("Response: " + maggie.getResponse("   "));
      System.out.println();
      
      System.out.println("Interactive mode (type 'quit' to exit):");
      String statement = "";

    System.out.println("=== Advanced Testing ===");
    System.out.println("Test 1 - Empty: " + maggie.getResponse(""));
    System.out.println("Test 2 - Spaces: " + maggie.getResponse("   "));
    System.out.println("Test 3 - Dog: " + maggie.getResponse("I love my DOG"));
    System.out.println("Test 4 - Cat: " + maggie.getResponse("CATS are great"));
    System.out.println("Test 5 - Mr.: " + maggie.getResponse("MR. Johnson is nice"));
    System.out.println("Test 6 - No keyword: " + maggie.getResponse("Programming is fun"));
    System.out.println("Test 7 - Mixed: " + maggie.getResponse("My brother has a cat"));
      
      while (!statement.equalsIgnoreCase("quit")) {
         System.out.print("You: ");
         statement = in.nextLine();
         
         if (!statement.equalsIgnoreCase("quit")) {
            System.out.println("Magpie: " + maggie.getResponse(statement));
         }
      }
      
      System.out.println("Goodbye!");
      in.close();
   }
}