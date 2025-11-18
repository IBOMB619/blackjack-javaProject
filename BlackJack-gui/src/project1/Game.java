package project1;

import java.io.File;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.concurrent.TimeUnit;
import javax.sound.sampled.*;

public class Game
{

	final String dealerName = "Dealer";
	private CardDeck gameDeck;
	private int wins, losses, draws;
	private Player dealer, human;
	final private int minBet = 10;
	private int playerBet, secondBet;
	private GUIController control;
	private boolean betPlaced = false;
	private int round;
	
	public Game() {
		
		gameDeck = new CardDeck(true);
		wins = 0;
		losses = 0;
		draws = 0;
		
		dealer = new Player();
		human = new Player();
		
		gameDeck.shuffle();
		
	}

	public void gameStart(GUIController newControl) {
		control = newControl;
		control.updateStats(wins, losses, draws);
		passOutCards();
		//this true resembles the first round bet
		askForBet(true);
		//betPlaced is a boolean that will turn true once a valid bet is entered 
		//inside the GUIController
		while(betPlaced != true) {
			//this loop will wait for a response from the user
			betPlaced = control.betPlaced();
			//this try catch block is used to slow down loop and wait for user response
			try {TimeUnit.MILLISECONDS.sleep(30);}
			catch (InterruptedException e)
			{e.printStackTrace();}
		}
		playerBet = control.getPlayerBet();
		//System.out.println("Game playerBet: " + playerBet);
		control.updateStats(wins, losses, draws);
		control.updateNarrator("\nYou bet $" + control.getPlayerBet());
		dealersFirst();

		//show player hand(GUI)
		showPlayerHand(human);
		//check to see if dealer face up card is 10 or higher
		//if so then check for 21
		if(dealer.getHand().getCard(0).getValue() >= 10 && resolveHands()) {
		} else {
		
		//if player hits 21 on initial 
		if(checkPlayerHand()) {
			control.resetBetPlaced();
			betPlaced = false;
			return;
		}
		//show player hand(TEXT)
		//showHand(human);
		if(control.getChips() > 0) {
			//this false resembles the second round bet
			askForBet(false);
			control.resetBetPlaced();
			betPlaced = false;
			while(betPlaced != true) {
				//this loop will wait for a response from the user
				betPlaced = control.betPlaced();
				//this try catch block is used to slow down loop and wait for user response
				try {TimeUnit.MILLISECONDS.sleep(30);}
				catch (InterruptedException e)
				{e.printStackTrace();}
			}
			secondBet = control.getPlayerBet();
			control.updateStats(wins, losses, draws);
			control.updateNarrator("\nYou bet $" + control.getSecondBet() + "\n");
			control.resetBetPlaced();
			control.disableHitnStay(2);
			betPlaced = false;
		}
		control.disableHitnStay(2);
		//ask user if they would like to hit/take another card
		control.makeChoice(gameDeck);
		//debug line
		//dealersSecond();
		resolvePlayer();
		control.updateStats(wins, losses, draws);
		}
	}
	
	private void showPlayerHand(Player player)
	{
		control.updatePlayerHand(human.getHand().getCard(0).getRow(),
				human.getHand().getCard(0).getCol(), human.getHand().getCard(1).getRow(),
				human.getHand().getCard(1).getCol());
	}

	//this method will check the players hand for a 21 on the initial hand out
	private boolean checkPlayerHand()
	{
		if(human.has21()) {
			control.updateNarrator("\nHit 21 on the draw! Winnings are doubled!\n");
			//this will play a sound clip
			playSound(1);
			wins++;
			//human.setChips(playerBet * 4);
			control.addChips(control.getPlayerBet() * 4);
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
			control.showDealers2nd(dealer.getHand().getCard(1).getRow(),
					dealer.getHand().getCard(1).getCol());
			
			control.updateNarrator("\nDealer and " + human.getName() + " both have BlackJack.\n");
			control.updateNarrator("We have a draw and your bet is returned.\n");
			
			human.setChips(playerBet);
			//this will play a sound clip
			playSound(1);
			draws++;
			return true;
		}
		//if dealer has 21 and player does not
		if(dealer.has21() && (human.has21() == false)) {
			control.showDealers2nd(dealer.getHand().getCard(1).getRow(),
					dealer.getHand().getCard(1).getCol());
			//debug lines
			//System.out.println("You Lose.");
			//System.out.println("Dealers hand: ");
			//showHand(dealer);
			//this will play a sound clip
			playSound(2);
			losses++;
			return true;
		}
		return false;
	}

	public void resolvePlayer() {
		//player has gone over 21
		if(human.getHand().handValue() > 21) {
			control.showDealers2nd(dealer.getHand().getCard(1).getRow(),
					dealer.getHand().getCard(1).getCol());
			
			control.updateNarrator("You Lose.\n");
			//this will play a sound clip
			playSound(2);
			losses++;
			return;
		}
		//when both dealer and player have equal value
		if(dealer.getHand().handValue() == human.getHand().handValue()) {
			control.showDealers2nd(dealer.getHand().getCard(1).getRow(),
					dealer.getHand().getCard(1).getCol());
			
			control.updateNarrator("Dealer and " + human.getName() + " both have " + dealer.getHand().handValue() + "\n");
			control.updateNarrator("We have a draw and player bet is returned.\n");

			//human.setChips(playerBet);
			control.addChips(control.getPlayerBet());

			//this will play a sound clip
			playSound(1);
			draws++;
		}
		//player has less than dealer
			if(human.getHand().handValue() < dealer.getHand().handValue()) {
				control.showDealers2nd(dealer.getHand().getCard(1).getRow(),
						dealer.getHand().getCard(1).getCol());
				
				control.updateNarrator("You Lose.\n");

				//this will play a sound clip
				playSound(2);
				losses++;
			}
			//if the dealer does not have 21 and player does or has a higher hand
			if(human.has21() || human.getHand().handValue() > dealer.getHand().handValue()) {
				control.showDealers2nd(dealer.getHand().getCard(1).getRow(),
						dealer.getHand().getCard(1).getCol());
				
				control.updateNarrator("You Win!\n");
				control.updateNarrator("Your Winnings:$" + (control.getPlayerBet() * 2) + "\n");
				//human.setChips(playerBet * 2);
				control.addChips(control.getPlayerBet() * 2);
				//this will play a sound clip
				playSound(1);
				wins++;
			}
		
	}
	
	//this method will ask the user for a bet in the beginning of the round
	//then it will ask again in the second round. 
	public void askForBet(boolean firstRound)
	{
		if(firstRound) {
			round = 1;
			control.disableHitnStay(1);
			control.updateNarrator("\nCurrent Chip Amount $" + control.getChips() + " (Min $10)Place your starting bet."
					+ "\nSelect option below then press bet to confirm.");
		} else {
			round = 2;
			control.disableHitnStay(1);
			control.updateNarrator("\nCurrent Chip Amount $" + control.getChips() + "(No Min)Second bet.");
			
		}
	}

	//this method will call the take card method with the game deck as a parameter
	//and give 2 cards to each player
	//to place specific cards in hand use getHand().rig()
	public void passOutCards() {
		dealer.getHand().takeCard(gameDeck);
		dealer.getHand().takeCard(gameDeck);
		human.getHand().takeCard(gameDeck);
		human.getHand().takeCard(gameDeck);
	}
	
	//this method will print out the first card in the dealers hand
	//nothing is returned
	public void dealersFirst() {
		control.updateDealers1st(dealer.getHand().getCard(0).getRow(),
				dealer.getHand().getCard(0).getCol());
		
		//debug lines
		//System.out.println("The dealer's first card is: ");
		//System.out.println(dealer.getHand().getCard(0));
	}
	
	//this method will print out the second card in the dealers hand
	//nothing is returned
	public void dealersSecond() {
		
		//debug lines
		//System.out.println("The dealer's second card is: ");
		//System.out.println(dealer.getHand());
	}
	
	public void showHand(Player chosen) {
		System.out.println(chosen.playerHas());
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
	
	//this method will validate the current bet amount and make sure
	//that a proper bet i placed and will return a boolean back to 
	//GUIController
	public boolean intValid(int bet) {
		int num = bet;
			
				if(round == 1) {
					//debug line
					//System.out.println("\nGame intValid (ROUND1)bet passed in: " + num);
					if(num >= 10 && num <= control.getChips()) {
						return true;
					}
				}
				if(round == 2) {
					//System.out.println("\nGame intValid (ROUND2)bet passed in: " + num);
					if(num >= 0 && num <= control.getChips() + control.getPlayerBet()) {
						return true;
					}
				}
		return false;
	}

	//this will play a sound for when the user wins the hand
	public void playSound(int choice) {
		String selected = "";
		
		if(choice == 1) {
			selected = "win.wav";
		}
		if(choice == 2) {
			selected = "loss.wav";
		}
		if(choice == 3) {
			selected = "card.wav";
		}
		if(choice == 4) {
			selected = "laugh.wav";
		}
		if(choice == 5) {
			selected = "start.wav";
		}
		if(choice == 6) {
			selected = "bet.wav";
		}		
		if(choice == 7) {
			selected = "confirm.wav";
		}
		File audioSelected = new File(selected);
		
		try
		{
			AudioInputStream audio = AudioSystem.getAudioInputStream(audioSelected);
			Clip clip = AudioSystem.getClip();
			clip.open(audio);
			clip.start();
		}
		catch (UnsupportedAudioFileException e)
		{ e.printStackTrace(); }
		catch (IOException e)
		{ e.printStackTrace(); }
		catch (Exception ex) {
		}
		
	}
	
	//this method is responsible for returning the human Player object
	public Player getHuman()
	{
		return human;
	}
	//this method is responsible for returning the dealer PLayer object
	public Player getDealer()
	{
		return dealer;
	}
	
}//end of class
	
	

