package project1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CardDeck 
{        
	private ArrayList<Card> deck;
	private Random randNum;

	
	public CardDeck() {
		deck = new ArrayList<Card>();
		
	}
	
	public CardDeck(boolean newDeck) {
		deck = new ArrayList<Card>();
		if(newDeck) {
			for(Suit suit: Suit.values()) {
				for(Rank rank: Rank.values()) {
					deck.add(new Card(suit, rank, suit.index, rank.index));
				}
			}
		}
	}
	
    public void addCard(Card newCard) {	
    	deck.add(newCard);
    }
    
    public void shuffle() {
    	ArrayList<Card> shuffled = new ArrayList<>();
    	
    	while(deck.size() > 0) {
    		int cardFromDeck = (int) (Math.random()*(deck.size()-1));
    		shuffled.add(deck.get(cardFromDeck));
    		deck.remove(cardFromDeck);
    	}
    	deck = shuffled;
    }
    
	public String toString() {
		String currentDeck = "";
		
		for(Card card: deck) {
			currentDeck += card;
			currentDeck += "\n";
	}
		
		return currentDeck;
	}

	public Card takeCard()
	{
		Card giveCard = new Card(deck.get(0));
		deck.remove(0);
		
		return giveCard;
	}
	
}
