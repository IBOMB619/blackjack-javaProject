package project1;

public enum Suit
{
	 HEART("Hearts", 0), DIAMOND("Diamonds", 2), CLUB("Clubs", 1), SPADE("Spades", 3);

	String suitName;
	int index;
	
	Suit(String suit, int i)
	{
		suitName = suit;
		index = i;
	}
	
	public String toString() {
		return suitName;
	}
}
