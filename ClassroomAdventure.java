import java.util.Scanner;

public class ClassroomAdventure
{
   public static void main(String args[])
   {
      int completeRooms = 0;
      Scanner input = new Scanner(System.in);
      StudentCenter sc = new StudentCenter();
      Library li = new Library();
      Office ho = new Office();
      TutorCenter tc = new TutorCenter();
      Cafeteria ca = new Cafeteria();
      
      System.out.println("It started as a normal day.  You went to school, as usual.");
      System.out.println("You sat down and opened your laptop, as usual.");
      System.out.println("You took a nap midway through the class, as usual.");
      System.out.println("But unlike usual, you didn't wake up to the professor ending his lecture.");
      System.out.println("Instead you find no one.");
      System.out.println("Press ENTER to continue.");
      input.nextLine();
      System.out.println("'What is going on?' you ask aloud, as if expecting an answer.");
      System.out.println("After a few minutes of fidgeting around in your desk, waiting for everyone to magically reappear, you decide to look around.");
      System.out.println("You need to find out what happened to everyone.");
      System.out.println("You walk into Professor Hedhli's Office, hoping to see him there, but you find no one.");
      System.out.println("'Best to look around here first' you tell yourself.");
      System.out.println("Press ENTER to continue.");
      input.nextLine();
      
      ho.playGame();
      completeRooms++;
      
      while(completeRooms < 5)
      {
         System.out.println();
         System.out.println("List of locations: Professor Hedhli's Office (HO), Student Center (SC), Library (LI), Tutoring Center (TC), and Cohen Hall Cafeteria (CA) ");
         System.out.println("Enter a Location that you would like to go to (type the code next to each location to travel) or enter 'progress' to view your progress: ");
         String location = input.nextLine();
         
         int k = 0;
         while(k == 0)
         {
            if(location.equalsIgnoreCase("sc"))
            {
               if(sc.playGame() == false)
               {
                  completeRooms++;
               }
               else
               {
                  System.out.println("You have already been here.");
               }
               k++;
            }
            else if(location.equalsIgnoreCase("li"))
            {
               if(li.playGame() == false)
               {
                  completeRooms++;
               }
               else
               {
                  System.out.println("You have already been here.");
               }
               k++;
            }
            else if(location.equalsIgnoreCase("tc"))
            {
               if(tc.playGame() == false)
               {
                  completeRooms++;
               }
               else
               {
                  System.out.println("You have already been here.");
               }
               k++;
            }
            else if(location.equalsIgnoreCase("ca"))
            {
               if(ca.playGame() == false)
               {
                  completeRooms++;
               }
               else
               {
                  System.out.println("You have already been here.");
               }
               k++;
            }
            else if(location.equalsIgnoreCase("ho"))
            {
               System.out.println("You have already been here.");
               k++;
            }
            else if(location.equalsIgnoreCase("progress"))
            {
               System.out.println("You have searched for clues in " + completeRooms + "/5 rooms.");
               k++;
            }
            else
            {
               System.out.println("You do not recognize that location.");
               k++;
            }
         }
      }
      
      System.out.println();
      System.out.println("In the end, it was just a false alarm.  No ghosts or zombies like you secretly thought to yourself.");
      System.out.println("Just you.");
      System.out.println("You should go home and relax now.");
      System.out.println("Congratulations, you figured aout the mystery and got out.");
      System.out.println("THE END");
      System.out.println();
      System.out.println();
      System.out.println();
      System.out.println();
      System.out.println();
       
      int k = 0;
      while(k < 1)
      {
         System.out.println("Do you want to view the epilogue?");
         String answer = input.nextLine();
         
         if(answer.equalsIgnoreCase("yes"))
         {
            System.out.println("In two days, everything returned back to normal.");
            System.out.println("It turns out the hoax was an ad campaign for Dairy Queen to promote their new frozen desert.");
            System.out.println("They were sued for their negligence and for inciting mass panic.");
            System.out.println("You never again ate Dairy Queen.");
            System.out.println("You also learned the importance of knowing Java, either during a false alarm or throughout real life.");
            System.out.println("WE HOPE YOU ENJOYED.  THANK YOU FOR READING AND PLAYING.");
            k++;
         }
         else if(answer.equalsIgnoreCase("no"))
         {
            System.out.println("WE HOPE YOU ENJOYED.  THANK YOU FOR READING.");
            k++;
         }
         else
         {
            System.out.println("Please enter a valid answer.");
         }
      }
      
   }
}