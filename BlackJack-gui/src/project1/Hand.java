package project1;

import java.util.ArrayList;

public class Hand 
{
	private ArrayList<Card> playerHand;
	
	Hand(){
		playerHand = new ArrayList<Card>();
	}
	
	public void takeCard(CardDeck deck) {
		playerHand.add(deck.takeCard());
	}
	
	public void discardHand(CardDeck deck) {
		for(Card card : playerHand) {
			deck.addCard(card);
		}
		playerHand.clear();
	}
	
	public int handValue() {
		int value = 0;
		int acesHeld = 0;
		
		for(Card card: playerHand) {
			value += card.getValue();
			if(card.getFace() == Rank.ACE) {
				acesHeld++;
			}
		}
		
		if(value > 21 && acesHeld > 0) {
			while(value > 21 && acesHeld > 0) {
				value -= 10;
				acesHeld--;
			}
		}
		
		return value;
	}
	
	public String toString() {
		String format = "";
		
		for(Card card: playerHand) {
			format += card + "\n";
		}
		return format;
	}

	public Card getCard(int i)
	{
		Card selected = playerHand.get(i);
		return selected;
	}

	//this method is for debugging and is used to set specific cards
	//in the hand
	public void rig()
	{
		//Card card1 = new Card(Suit.SPADE, Rank.ACE, );
		//Card card2 = new Card(Suit.DIAMOND, Rank.TEN);
		
		//playerHand.add(card1);
		//playerHand.add(card2);
		
	}

	public Card getDealtCard()
	{
		Card dealt = null;
		for(int i = 0; i < playerHand.size(); i++) {
			if(i == (playerHand.size() - 1)){
				dealt = getCard(i);
			}
		}
		return dealt;
	}
	
	
	
	
}
