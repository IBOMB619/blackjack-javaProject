package project1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Card extends CardDeck
{
	
	private Suit suit;
	private Rank rank;
	
	
	public Card(Suit newSuit, Rank newRank) {
		suit = newSuit;
		rank = newRank;
	}
	
	//copy constructor
	public Card(Card otherCard)
	{
		suit = otherCard.suit;
		rank = otherCard.rank;
	}

	public int getValue() {
		return rank.value;
	}
	
	public Suit getSuit() {
		return suit;
	}
	
	public Rank getFace() {
		return rank;
	}
	
	@Override
	public String toString() {
		return "|" + rank + " of " + suit + "|" + " (" + rank.value + ")";
 	}
}
