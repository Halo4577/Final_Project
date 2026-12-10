/*
 * Name : Hector-Roman Gutierrez
 * Date:12/9/26
 * Desc: This is the Main program that runs the BlackJack Game
 */
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        BlackJack_Deck deck = new BlackJack_Deck();
	        BlackJack_Player player = new BlackJack_Player("Player");
	        BlackJack_Player dealer = new BlackJack_Player("Dealer");
	        
	        //Deals Cards
	        player.hit(deck);
	        player.hit(deck);
	        dealer.hit(deck);
	        dealer.hit(deck);

	        boolean standing = false;
	        
	        System.out.println("Dealer's hand: " + dealer.getHand() + " = " + dealer.getHand().getTotal());
	        
	        //Loops until the player is over 21 or stands
	        while (standing == false && !player.isBust()) {
	            System.out.println("Your hand: " + player.getHand()
	                + " = " + player.getHand().getTotal());
	            System.out.print("Hit or stand? (h/s): ");
	            String choice = input.nextLine();
	            if(choice.equalsIgnoreCase("h")) {
	            	player.hit(deck);
	            }else if (choice.equalsIgnoreCase("s")) {
	            	standing = true;
	            }else{
	            	System.out.println("Invalid Character, please type h or s!");
	            }

	        }
	        int playerTotal = player.getHand().getTotal();
	        int dealerTotal = dealer.getHand().getTotal();
	        
	        // Checks if player is over 21 if not, dealer draws if under 17
	        if(player.isBust()) {
	        	System.out.println("Your hand: " + player.getHand()
                			+ " = " + player.getHand().getTotal());
	        	System.out.println("Over 21! You bust! Dealer Wins!");
	        	System.exit(0);
	        }else {
	        	dealer.dealerTurn(deck);
	        }
	        
	        dealerTotal = dealer.getHand().getTotal();
	        // checks to see who the winner is
	        if (dealer.isBust()) {
		        System.out.println("Dealer's hand: " + dealer.getHand() + " = " + dealer.getHand().getTotal());
	            System.out.println("Dealer busts! You win!");
	        } else if (playerTotal > dealerTotal ) {
	            System.out.println("High Number! You win!");
	        } else if (playerTotal < dealerTotal) {
		        System.out.println("Dealer's hand: " + dealer.getHand() + " = " + dealer.getHand().getTotal());
	            System.out.println("Lower Number! You Lose!");
	        } else if(playerTotal == dealerTotal) {
	            System.out.println("Same Number! Its a Draw!");
	        }
	    
    }
}
