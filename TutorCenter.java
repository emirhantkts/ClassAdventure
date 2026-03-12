import java.util.Scanner;

public class TutorCenter implements Room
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
      
         System.out.println("You have arrived at the Tutoring Center.");
         System.out.println("The room is empty and dark when a projector suddenly turns on and starts typing.");
         System.out.println("The screen reads 'DISPLAY.'");
         System.out.println("Every student who passes through after hours, has to pass this simple test.");
         System.out.println("You understand there will be no exception for you.");
         System.out.println("You think you hear an evil laugh coming from the computer.");
         System.out.println("After a few seconds, you hear a sound of a computer whirring and the following text appears on the projection:");
         System.out.println("  Scenario: You are trying to read a file, but the file does not exist.");
      
         int k = 0;
         while(k < 1)
         {
            System.out.println("  What exception would you use in this situation?");
            System.out.println("The computer prompts you for an answer (type the name of the exception without any spaces):");
            answer = input.nextLine();
            
            try
            {
               if (answer.equalsIgnoreCase("filenotfoundexception"))
               {
                  System.out.println("Correct! FileNotFoundException is used when a file cannot be found.");
                  k++;
               } 
               else 
               {
                  throw new Exception("The computer heats up to the point where it burns your hand.\nYou have a feeling that was not the right answer.");
               }
            } 
            catch (Exception e)
            {
               System.out.println(e.getMessage());
            }
         }
         System.out.println("Press ENTER to continue.");
         input.nextLine();
         System.out.println("A small groan eminates from the computer as it shuts off.");
         System.out.println("You get startled as you hear the computer start up again.  This time however, it doesn't ask you a question.");
         System.out.println("Instead, the screen continuously replays a video of people running out of a building in a panic.");
         System.out.println("'This room gives me the creeps' you tell yourself as you turn around and walk out of the Tutoring Center.");
         complete = true;
         return false;
      }
      else
      {
         return true;
      }
   }
}