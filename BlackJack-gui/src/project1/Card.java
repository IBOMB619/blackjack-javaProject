package project1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Card extends CardDeck
{
	
	private Suit suit;
	private Rank rank;
	private int row;
	private int col;
	
	public Card(Suit newSuit, Rank newRank, int newRow, int newCol) {
		suit = newSuit;
		rank = newRank;
		row = newRow;
		col = newCol;
	}
	
	//copy constructor
	public Card(Card otherCard)
	{
		suit = otherCard.suit;
		rank = otherCard.rank;
		row = otherCard.row;
		col = otherCard.col;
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
	
	public int getRow() {
		return row;
	}
	
	public int getCol() {
		return col;
	}
	
	@Override
	public String toString() {
		return "|" + rank + " of " + suit + "|" + " (" + rank.value + ")";
 	}
}
