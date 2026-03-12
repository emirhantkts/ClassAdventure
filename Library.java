import java.util.Scanner;

public class Library implements Room
{
   boolean complete = false;
   
   public boolean getComplete()
   {
      return complete;
   }
   
   public boolean playGame()
   {
      if(complete == false)
      {
         Scanner input = new Scanner(System.in);
         String answer = "";
      
         System.out.println("You arrived at the Library.");
         System.out.println("You look at your surroundings, wondering to yourself what happened to everyone.");
         System.out.println("You continue upstairs and find a mess of survival and safety books strewn around haphazardly.");
         System.out.println("While walking up to a nearly emptied bookcase, you find 4 books.");
         
         int k = 0;
         while(k < 1)
         {
            System.out.println("Will you inspect the books? (type 'yes' or 'no')?");
            answer = input.nextLine();
         
            if(answer.equalsIgnoreCase("yes"))
            {
               System.out.println("You get closer to the bookcase.");
               k++;
            }
            else if(answer.equalsIgnoreCase("no"))
            {
               System.out.println("'You can always come back' you remind yourself.");
               System.out.println("'You need to stop talking to yourself,' you tell yourself.");
               return true;
            }
            else
            {
               System.out.println("You don't even know what you are saying to yourself anymore.");
               System.out.println("You ask yourself again.");
            }
         }
         System.out.println("Press ENTER to continue.");
         input.nextLine();
         System.out.println("On it, you see a question etched into the wood.");
         System.out.println("'dataType != primitive?'");
         System.out.println("You take then take a look at the books.");
         System.out.println("The first book is called 'String Theory 101.'");
         System.out.println("The second book is called '372 Ways to Lead a Double Life.'");
         System.out.println("The third book is called 'Top 50 Parade Floats.'");
         System.out.println("The fourth book is called 'Disney Character Encyclopedia 72' Edition'");
         System.out.println("It looks like one of these books might hold some information on what happened around here.'");
      
         int l = 0;
         while(l == 0)
         {
            System.out.println("Please select a book (1, 2, 3, or 4): ");
            String ans = input.nextLine();
         
            if(ans.equalsIgnoreCase("1"))
            {
               System.out.println("You pick up the first book.");
               l++;
            }
            else if(ans.equalsIgnoreCase("2"))
            {
               System.out.println("You skim through the second book but find nothing to help you.");
            }
            else if(ans.equalsIgnoreCase("3"))
            {
               System.out.println("You skim through the third book but find nothing to help you.");
            }
            else if(ans.equalsIgnoreCase("4"))
            {
               System.out.println("You skim through the fourth book but find nothing to help you.");
            }
            else
            {
               System.out.println("That's not a book.");
            }
         }
      
         System.out.println("Press ENTER to continue.");
         input.nextLine();
         System.out.println("You flip through the book, when page 101 catches your eye.");
         System.out.println("You look past the diagrams to find random arrows all pointing to a picture of an intense avalanche or blizzard.");
         System.out.println("You decide this is all the information you can get here.");
         System.out.println("This place gives you the creeps anyways.");
         System.out.println("You walk back downstairs and walk through the doors.");
         complete = true;
         return false;
      }
      else
      {
         return true;
      }
   }
}