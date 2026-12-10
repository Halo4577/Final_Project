//Setters and Getters for making cards
public class BlackJack_Cards {
	private String suit;
	private String rank;
	private int value;
	
	public BlackJack_Cards(String suit, String rank, int value) {
		this.suit =  suit;
		this.rank = rank;
		this.value = value;
	}
	
	public String getSuit() {
		return suit;
	}

	public String getRank() {
		return rank;
	}

	public int getValue() {
		return value;
	}
	
	@Override
    public String toString() {
        return rank + " of " + suit;
    }
	
}
