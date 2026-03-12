import java.util.Scanner;

public class Office implements Room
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
      
         System.out.println("You arrived at the Office.");
         System.out.println("On Professor Hedhli's desk, you see an example test named 'Magnus Opus.'");
         System.out.println("You also see a lock on one of his drawers with a single input and a piece of tape that says 'Answer is #1.'");
         System.out.println("It would be unbelievably easy to open the lock by simply burte forcing one of the 4 total combinations.");
         
         int k = 0;
         while(k < 1)
         {
            System.out.println("Will you brute force the lock on the Professor's lock?");
            answer = input.nextLine();
         
            if(answer.equalsIgnoreCase("yes"))
            {
               System.out.println("Doing so would ruin your moral integrity and devotion to honesty.  Are you sure?");
               answer = input.nextLine();
               if(answer.equalsIgnoreCase("yes"))
               {
                  System.out.println("You are taken aback by your readiness to betray morality and Professor Hedhli.");
                  System.out.println("You decide to face this challenge just as he would want you to.");
               }
               else if(answer.equalsIgnoreCase("no"))
               {
                  System.out.println("You tell yourself that you did the right thing and face the test, knowing Professor Hedhli would be proud of you.");
               }
               else
               {
                  System.out.println("No matter what you tell yourself, you are not willing to disappoint Professor Hedhli like that.");
               }
               k++;
            }
            else if(answer.equalsIgnoreCase("no"))
            {
               System.out.println("You tell yourself that you did the right thing and face the test, knowing Professor Hedhli would be proud of you.");
               k++;
            }
            else
            {
               System.out.println("You don't even know what you are saying to yourself anymore.");
               System.out.println("You ask yourself again.");
            }
         }
         System.out.println("Press ENTER to continue.");
         input.nextLine();
         System.out.println("You look at the test before you.");
         System.out.println("You feel it almost whisper to you.");
         System.out.println("It asks you 'How many times will the inner loop run in this nested loop?'\n" + 
                           "  for (int i = 1; i <= 3; i++)\n" +
                           "  {\n" +
                           "     for (int j = 1; j <= 4; j++)\n" +
                           "     {\n" +
                           "        System.out.println(i + \", \" + j);\n" +
                           "     }\n" +
                           "  }");
         System.out.println("A. 3");
         System.out.println("B. 4");
         System.out.println("C. 12");
         System.out.println("D. None of the Above");
      
         int l = 0;
         while(l == 0)
         {
            System.out.println("Please select an answer (A, B, C, or D): ");
            String ans = input.nextLine();
         
            if(ans.equalsIgnoreCase("a"))
            {
               System.out.println("You enter a single A into the lock, but nothing happens.");
            }
            else if(ans.equalsIgnoreCase("b"))
            {
               System.out.println("You enter a single B into the lock, but nothing happens.");
            }
            else if(ans.equalsIgnoreCase("c"))
            {
               System.out.println("You enter a single C into the lock.");
               l++;
            }
            else if(ans.equalsIgnoreCase("d"))
            {
               System.out.println("You enter a single D into the lock, but nothing happens.");
            }
            else
            {
               System.out.println("'That's not a valid answer' you tell yourself.");
            }
         }
      
         System.out.println("Press ENTER to continue.");
         input.nextLine();
         System.out.println("With a tiny, unceremonius click, the lock is dismantled.");
         System.out.println("You pull open the drawer to find newspaper clippings.");
         System.out.println("The clippings speak of a doomsday event.");
         System.out.println("The next Ice Age.");
         System.out.println("Is it really true?");
         System.out.println("You need to find more information out there.");
         System.out.println("You leave Professor Hedhli's Office.");
         complete = true;
         return false;
      }
      else
      {
         return true;
      }
   }
}