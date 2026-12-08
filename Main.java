import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        BlackJack_Deck deck = new BlackJack_Deck();
	        BlackJack_Player player = new BlackJack_Player("Player");
	        BlackJack_Player dealer = new BlackJack_Player("Dealer");

	        player.hit(deck);
	        player.hit(deck);

	        boolean standing = false;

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
	        
	        if(player.isBust()) {
	        	System.out.println("Over 21! You bust! Dealer Wins!");
	        }else {
	        	dealer.dealerTurn(deck);
	        }

	    
    }
}
