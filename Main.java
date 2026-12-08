public class Main {
	public static void main(String[] args) {
		BlackJack_Deck deck = new BlackJack_Deck();
		BlackJack_Hand player = new BlackJack_Hand();
		BlackJack_Hand dealer = new BlackJack_Hand();
		player.addCard(deck.dealCard());
		player.addCard(deck.dealCard());
		dealer.addCard(deck.dealCard());
		dealer.addCard(deck.dealCard());
		System.out.println(player);   //
		System.out.println(player.getTotal());   //
		System.out.println(dealer);   
		System.out.println(dealer.getTotal());   //
    }
}
