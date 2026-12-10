import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BlackJack_Deck {
	private List<BlackJack_Cards> card= new ArrayList<>();
	//Creates cards
	public BlackJack_Deck(){
		String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
		String[] ranks = {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};
		int[] values = {2,3,4,5,6,7,8,9,10,10,10,10,11};
		
		//loops 
		for (int i = 0;i < suits.length;i++) {
			for (int j = 0; j < ranks.length; j++) {
                card.add(new BlackJack_Cards(suits[i], ranks[j], values[j]));
            }
		}
		Collections.shuffle(card);
	}
	// deals the cards
	public BlackJack_Cards dealCard() {
		//Stops the program from crashing
	    if (card.isEmpty()) {
	        return null;
	    }
	    return card.remove(0);
	}
}
