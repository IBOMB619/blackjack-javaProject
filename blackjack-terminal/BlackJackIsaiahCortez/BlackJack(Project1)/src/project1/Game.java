package project1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Game extends Main
{
	private CardDeck gameDeck;
	private int wins, losses, draws;
	private Player dealer, human;
	final private int minBet = 10;
	private int playerBet, secondBet;
	
	public Game() {
		gameDeck = new CardDeck(true);
		wins = 0;
		losses = 0;
		draws = 0;
		
		dealer = new Player();
		human = new Player();
		
		gameDeck.shuffle();
	}
	
	public void getPlayerName() {
		String humanName;
		Scanner scan = new Scanner(System.in);
		
		dealer.setName(dealerName);
		
		System.out.print("Please enter name: ");
		humanName = scan.nextLine();
		human.setName(humanName);
	}

	public void gameStart() {
		passOutCards();
		
		//this true resembles the first round bet
		askForBet(true);
		dealersFirst();
		//check to see if dealer face up card is 10 or higher
		//if so then check for 21
		if(dealer.getHand().getCard(0).getValue() >= 10) {
			if(resolveHands()) {
				return;
			}
		}
		//show player hand
		showHand(human);
		//if player hits 21 on initial 
		if(checkPlayerHand()) {
			return;
		}
		
		//this false resembles the second round bet
		askForBet(false);
		human.makeChoice(gameDeck);
		dealersSecond();
		resolvePlayer();
		
	}
	
	//this method will check the players hand for a 21 on the initial hand out
	private boolean checkPlayerHand()
	{
		if(human.has21()) {
			System.out.println("Hit 21 on the draw! Winnings are doubled!");
			wins++;
			human.setChips(playerBet * 4);
			return true;
		}
		return false;
	}
	
	//this will check for a 21 on the first round if the dealers
	//first card is >= 10
	private boolean resolveHands()
	{
		//if both dealer and player have 21
		if(dealer.has21() && human.has21()) {
			System.out.println("Dealer and " + human.getName() + " have BlackJack.");
			System.out.println("We have a draw and player bet is returned.");
			
			human.setChips(playerBet);
			draws++;
			return true;
		}
		//if dealer has 21 and player does not
		if(dealer.has21() && human.has21() == false) {
			System.out.println("You Lose.");
			System.out.println("Dealers hand: ");
			showHand(dealer);
			losses++;
			return true;
		}
		return false;
	}

	public void resolvePlayer() {
		//player has gone over 21
		if(human.getHand().handValue() > 21) {
			System.out.println("You Lose.");
			losses++;
			return;
		}
		//when both dealer and player have equal value
		if(dealer.getHand().handValue() == human.getHand().handValue()) {
			System.out.println("Dealer and " + human.getName() + " both have " + dealer.getHand().handValue());
			System.out.println("We have a draw and player bet is returned.");

			human.setChips(playerBet);
			draws++;
		}
		//player has less than dealer
			if(human.getHand().handValue() < dealer.getHand().handValue()) {
				System.out.println("You Lose.");
				losses++;
			}
			//if the dealer does not have 21 and player does or has a higher hand
			if(human.has21() || human.getHand().handValue() > dealer.getHand().handValue()) {
				System.out.println("You Win");
				human.setChips(playerBet * 2);
				System.out.println("Your Winnings: " + (playerBet * 2));
				wins++;
			}
		
	}
	
	private void askForBet(boolean firstRound)
	{
		if(firstRound) {
		while(playerBet < 10) {
			System.out.println("Current Chip Amount $" + human.getChips() + " (Min $10) Place your starting bet: ");
				playerBet = intValid(true);
				human.bet(playerBet);
			}
		} else {
			while(secondBet >= 0) {
			System.out.println("Current Chip Amount $" + human.getChips() + "(No Min)Second bet: ");
				secondBet = intValid(false);
				playerBet += secondBet;
				human.bet(secondBet);
				return;
			}
		}
	}

	public void passOutCards() {
		dealer.getHand().takeCard(gameDeck);
		dealer.getHand().takeCard(gameDeck);
		human.getHand().takeCard(gameDeck);
		human.getHand().takeCard(gameDeck);
	}
	
	
	public void dealersFirst() {
		System.out.println("The dealer's first card is: ");
		System.out.println(dealer.getHand().getCard(0));
		System.out.println("Dealer's second card is face down.\n");
	}
	
	public void dealersSecond() {
		System.out.println("The dealer's hand is: ");
		System.out.println(dealer.getHand());
	}
	
	public void showHand(Player chosen) {
		System.out.println(chosen.playerHas());
	}
	
	public boolean playAgain() {
		String choice = "z";
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Would you like to play another hand(Y/N)?");
		while(!(choice.equals("y") || choice.equals("n") )) {
			choice = scan.nextLine().toLowerCase();
			
			if(choice.equals("y")) {
					return true;
			}
		}
		return false;
	}
	
	//this will clear hands and reset the playing deck
	public void reset()
	{
		dealer.getHand().discardHand(gameDeck);
		human.getHand().discardHand(gameDeck);
		gameDeck.shuffle();
		playerBet = 0;
		secondBet = 0;
	}

	//this method will print out the game stats for the player
	public void showStats()
	{
		System.out.println(human.getName() + " stats:");
		System.out.println("Wins: " + wins + " Draws: " + draws + " Losses: " + losses);
		System.out.println("Total winnings: $" + (human.getChips() - 150));
		System.out.println("Thanks for playing!");
	}
	
	//this method is to validate ints passed in from the user
	//in order to be placed as bets
	private int intValid(boolean round) {
		int num = 0;
		Scanner scan = new Scanner(System.in);
		
		try {
			num = scan.nextInt();
			}
			catch(InputMismatchException e){
				System.out.println("Invalid Number!");
			} 
			finally {
				if(num >= 0 && num <= human.getChips()) {
					return num;
				}
			}
		return 0;
	}
	
	//this method is to validate the string value passed in from the user
	//when prompted for player name
	private String stringValid() {
		String value = "";
		Scanner scan = new Scanner(System.in);
		
		try {
			 value = scan.nextLine();
			}
			catch(InputMismatchException e){
				System.out.println("Invalid Choice!");
			} 
			finally {
				if(!(value.equals("Y") || value.equals("y") || 
						value.equals("N")  || value.equals("n") )) {
					return value;
				}
			}
		return "";
	}
	
}//end of class
	
	

