import java.util.Scanner;

public class StudentCenter implements Room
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
      
         System.out.println("You have arrived at the Student Center.");
         System.out.println("While you wander around the empty lobby, another student approaches you and asks for help on their Computer Science homework.");
         System.out.println("You question them on the whereabouts of everybody else, but they insist on you helping them with their work.");
         System.out.println("Perhaps you can help them to find out what's going on.");
      
         int k = 0;
         while(k < 1)
         {
            System.out.println("Will you help the student (type 'yes' or 'no')?");
            answer = input.nextLine();
         
            if(answer.equalsIgnoreCase("yes"))
            {
               System.out.println("You decide to help student and they enthusiastically thank you.");
               k++;
            }
            else if(answer.equalsIgnoreCase("no"))
            {
               System.out.println("You vaguely remember Professor Hedhli saying something about teamwork and working together.");
               System.out.println("You decide to help the student anyways.");
               k++;
            }
            else
            {
               System.out.println("You respond '" + answer + "' to the student.");
               System.out.println("They look a little hesitant to ask you again, but they pose the question again.");
            }
         }
         System.out.println("Press ENTER to continue.");
         input.nextLine();
         System.out.println("The student shows you their crumpled study guide.");
         System.out.println("The question is: ");
         System.out.println("'What is the resulting array of the following code:'\n");
         System.out.println("  int[] array = int[5];\n" +
                        "  for(int i = 5; i > 0; i--)\n" +
                        "  {\n" +
                        "     array[i] = i;\n" + 
                        "  }\n");
         System.out.println("A. [5, 4, 3, 2, 1]");
         System.out.println("B. [5, 5, 5, 5, 5]");
         System.out.println("C. [1, 2, 3, 4, 5]");
         System.out.println("D. [4, 3, 2, 1, 0]");
      
         int l = 0;
         while(l == 0)
         {
            System.out.println("Please type in your answer (a, b, c, or d): ");
            String ans = input.nextLine();
         
            if(ans.equalsIgnoreCase("a"))
            {
               System.out.println("That answer is incorrect, you tell yourself.");
            }
            else if(ans.equalsIgnoreCase("b"))
            {
               System.out.println("That answer is incorrect, you tell yourself.");
            }
            else if(ans.equalsIgnoreCase("c"))
            {
               System.out.println("'This is the correct answer' you tell the student.");
               l++;
            }
            else if(ans.equalsIgnoreCase("d"))
            {
               System.out.println("That answer is incorrect, you tell yourself.");
            }
            else
            {
               System.out.println("That answer isn't valid, you tell yourself.");
            }
         }
      
         System.out.println("Press ENTER to continue.");
         input.nextLine();
         System.out.println("You explain the concept to them and they finally understand it.");
         System.out.println("Before the student walks away, you ask them about what happened to everyone.");
         System.out.println("They explain that due to an event, everyone was told to evacuate the school.");
         System.out.println("'What are you doing here then?' you ask the student.");
         System.out.println("'I just really needed help because this homework is due tomorrow.' they reply nonchalantly.");
         System.out.println("They wander off into the eerily empty hallways from where they came from.");
         System.out.println("You decide it's time to get going too.");
         complete = true;
         return false;
      }
      else
      {
         return true;
      }
   }
}