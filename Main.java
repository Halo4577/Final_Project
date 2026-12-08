public class Main {
	public static void main(String[] args) {
		BlackJack_Deck deck = new BlackJack_Deck();
		BlackJack_Hand hand = new BlackJack_Hand();
		hand.addCard(new BlackJack_Cards("Spades", "Ace", 11));
		hand.addCard(new BlackJack_Cards("Hearts", "King", 10));
		System.out.println(hand.getTotal());
    }
}
