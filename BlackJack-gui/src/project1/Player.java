package project1;

import java.util.Scanner;

public class Player
{
	private String name;
	private Hand playerHand;
	private int chips;
	
	public Player() {
		name = "HUMANPLAYERNONAME";
		playerHand = new Hand();
		chips = 500;
	}
	
	
	public void bet(int playerBet) {
		
		if(playerBet <= chips) {
			chips -= playerBet;
		} else {
			System.out.println("Exceeds your chip balance! (" + chips + ")");
		}
		
	}
	
	public Hand getHand() {
		return playerHand;
	}
	
	public void setHand(Hand newHand) {
		playerHand = newHand;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String newName) {
		name = newName;
	}
	
	public Card hit(CardDeck deck) {
		//System.out.println(this.getName() + " takes card.");
		playerHand.takeCard(deck);
		this.getHand();
		return this.getHand().getDealtCard();
	}
	
	public boolean has21() {
		if(playerHand.handValue() == 21) {
			return true;
		}
		
		return false;
	}
	
	public String playerHas() {
		//String format = name;
		String format = playerHand.toString();
		return format;
	}


	public int getChips()
	{
		return chips;
	}
	
	//this will add/subtract from the players chip count
	public void setChips(int amount) 
	{
		chips += amount;
	}
	
	
}//end of class
