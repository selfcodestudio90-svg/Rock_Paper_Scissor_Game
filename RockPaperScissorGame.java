import java.util.*;

public class RockPaperScissorGame {
    public static void main(String[] args) {
        System.out.println("Welcome to our SelfCode Studio");
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        
        System.out.println("Enter Your Name: ");
        String username = sc.nextLine();
        
        int choice; 

        do {
            System.out.println("\n1. Rock \n2. Paper \n3. Scissor \n4. Exit");
            System.out.print("Enter your choice: ");
            
            choice = sc.nextInt(); 
            
            if (choice == 4) {
                System.out.println("Exiting the game...");
                break; 
            }
            
            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice! Please select between 1 and 4.");
                continue; 
            }

            String[] Option = {"Rock", "Paper", "Scissor"};
            int computer = random.nextInt(3) + 1; 
            
            System.out.println("Computer chose: " + Option[computer - 1]);
            System.out.println(username + " chose: " + Option[choice - 1]);

            if (choice == computer) {
                System.out.println("Game is draw, nobody wins!");
            } 
            else if ((choice == 1 && computer == 3) || (choice == 2 && computer == 1) || (choice == 3 && computer == 2)) {
                System.out.println(username + " is the winner! 🎉");
            } 
            else {
                System.out.println("Computer is the winner! 😢");
            }  

        } while (choice != 4); 

        System.out.println("\nThanks for playing at SelfCode Studio, " + username + "!");
        
        // --- CLEAN & SHORT ENGAGEMENT PRINT FOR SHORTS ---
        System.out.println("\n=============================================");
        System.out.println("🔥 NEXT PROJECT CHALLENGE? 🔥");
        System.out.println("=============================================");
        System.out.println("👉 DROP YOUR NEXT GAME OR CODE IDEA IN THE COMMENTS!");
        System.out.println("What should SelfCode Studio build next in Java?");
        System.out.println("=============================================");
        
        sc.close();
    }
}
