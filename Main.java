public class Main {
	public static void main(String[] args) {
		BlackJack_Deck deck = new BlackJack_Deck();
		for (int i = 0; i < 52; i++) {
		    BlackJack_Cards c = deck.dealCard();
		    System.out.println(c);
		}
    }
}
