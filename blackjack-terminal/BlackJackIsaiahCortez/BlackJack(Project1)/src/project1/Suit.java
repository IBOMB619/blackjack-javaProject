package project1;

public enum Suit
{
	 HEART("Hearts"), DIAMOND("Diamonds"), CLUB("Clubs"), SPADE("Spades");

	String suitName;
	
	Suit(String suit)
	{
		suitName = suit;
	}
	
	public String toString() {
		return suitName;
	}
}
