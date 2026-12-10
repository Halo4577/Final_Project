import java.util.ArrayList;
import java.util.List;
//Creates the hands for the Dealer and Player
public class BlackJack_Hand {
	private List<BlackJack_Cards> cards = new ArrayList<>();
	
	public void addCard(BlackJack_Cards c) {
		cards.add(c);
	}
	
	
	public int getTotal() {
		
	    int total = 0;
	    int aceCount = 0;
	    //Increases Ace Count if dealer or player has one
	    for (BlackJack_Cards c : cards) {
	        total += c.getValue();
	        if (c.getRank().equals("Ace")) {
	            aceCount++;
	        }
	    }
	    //If the dealer or player has one and is over 21, subtract total by 10
	    while (total > 21 && aceCount > 0) {
	        total -= 10;
	        aceCount--;
	    }
	
	    return total;
	}

	@Override
	public String toString() {
		return cards.toString();
	}
	
}
