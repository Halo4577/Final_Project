//creates the player and dealer
public class BlackJack_Player {
	private String name;
    private BlackJack_Hand hand = new BlackJack_Hand();
    

    public BlackJack_Player(String name) {
        this.name = name;
    }

    public void hit(BlackJack_Deck deck) {
        hand.addCard(deck.dealCard());
    }

    public boolean isBust() {
        return hand.getTotal() > 21;
    }

    public BlackJack_Hand getHand() {
        return hand;
    }

    public String getName() {
        return name;
    }
    //Dealer only hits when under 17
    public void dealerTurn(BlackJack_Deck deck) {
    	while(hand.getTotal() < 17) {
    		hit(deck);
    	}
    }
}
