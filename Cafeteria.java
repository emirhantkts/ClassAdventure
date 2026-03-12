import java.util.Scanner;

public class Cafeteria implements Room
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
         int ans = 0;
         int k = 0;
         
         System.out.println("You have arrived at the Cohen Hall Cafeteria.");
         System.out.println("This whole mystery has made you hungry.");
         System.out.println("You look over to the vending machines, then to the closed but unguarded main food hall.");
         while(k < 1)
         {
            System.out.println("Will you steal the food?");
            answer = input.nextLine();
            if(answer.equalsIgnoreCase("yes"))
            {
               System.out.println("You ate and left the cafeteria, but you learned nothing.");
               return true;
            }
            else if(answer.equalsIgnoreCase("no"))
            {
               System.out.println("You decide to buy food from the vending machine.");
               k++;
            }
            else
            {
               System.out.println("You don't even know what you are saying to yourself anymore.");
               System.out.println("You ask yourself again.");
            }
         }
         
         System.out.println("You look at the vending machine and spot a note on it.");
         System.out.println("At first glance, you thought it was an 'Out of Order' sign, however, this one said the following:");
         System.out.println("What is the output of this code: \n"+
                               "   int[] arr = {15, 25, 35, 45, 55}; \n" +
                               "   arr[2] = arr[3] + arr[4]; \n" +
                               "   System.out.println(arr[2]);");
         System.out.println("How they managed to develop a vending machine that would do all this was beyond you.");
         System.out.println("But never one to back down from a Computer Science challenge, you attempt the question.");
         int l = 0;
         while(l == 0)
         {
            System.out.println("What is the answer?");
            ans = input.nextInt();
            
            if (ans == 100)
            {
               System.out.println("The machine gives a satisfied beep.");
               l++;
            } 
            else 
            {
               System.out.println("The machine gives an unsatisfied beep.");
               System.out.println("You realize your answer is wrong.");
            }
         } 
         
         System.out.println("Press ENTER to continue.");
         input.nextLine();
         input.nextLine();
         System.out.println("You put in a 5 dollar bill and the vending machine dispenses all of its contents.");
         System.out.println("Among the food that spilled out of the machine, you find a flashdrive.");
         System.out.println("Weary of a virus, but desperate to find answers, you plug in the flashdrive to your laptop.");
         System.out.println("You find an article that talks about the freezing temperatures and the effects of it on the human body.");
         System.out.println("You are driven to horror as you see pictures of frostbite victims and people caught in blizzards.");
         System.out.println("You quickly shut your laptop and decide it is time to leave, but not before taking some snacks for the road.");
         complete = true;
         return false;
      }
      else
      {
         return true;
      }
   }
}