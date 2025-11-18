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
		chips = 150;
	}
	
	
	public void bet(int playerBet) {
		
		if(playerBet <= chips) {
			chips -= playerBet;
		} else {
			System.out.println("Exceeds your chip balance! (" + chips + ")");
		}
		
	}
	
	public void makeChoice(CardDeck deck) {
		//1 - win/stay, 2 - loss
		
		Scanner scan = new Scanner(System.in);
		String choice = "z";
		
		System.out.println("Would you like to Hit (Y/N): ");
		while(!(choice.equals("n"))) {
		choice = scan.nextLine().toLowerCase();
		
		
		if(choice.equals("y")) {
				this.hit(deck);
				//check for 21 if busted resolve
				if(this.getHand().handValue() > 21) {
					System.out.println("Sorry you have gone over. Your total is: " 
										+ this.getHand().handValue());
					return;
				}
				System.out.println(this.playerHand.toString());
				System.out.println("Would you like to Hit (Y/N): ");
			} else if(choice.equals("n")){
				System.out.println("You stay.");
			} else {
				System.out.println("Invalid Input!");
				System.out.println("Would you like to Hit (Y/N): ");
			}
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
	
	public void hit(CardDeck deck) {
		System.out.println(this.getName() + " takes card.");
		playerHand.takeCard(deck);
		this.getHand();
	}
	
	public boolean has21() {
		if(playerHand.handValue() == 21) {
			return true;
		}
		
		return false;
	}
	
	public String playerHas() {
		String format = name;
		format += " has:\n" + playerHand;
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
