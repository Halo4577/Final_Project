public class Main {
	public static void main(String[] args) {
		BlackJack_Deck deck = new BlackJack_Deck();
		BlackJack_Player dealer = new BlackJack_Player("Dealer");
		dealer.hit(deck);
		dealer.hit(deck);
		dealer.dealerTurn(deck);
		System.out.println(dealer.getHand() + " = " + dealer.getHand().getTotal());
    }
}
