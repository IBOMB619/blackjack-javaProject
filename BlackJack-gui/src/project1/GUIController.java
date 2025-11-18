package project1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.concurrent.TimeUnit;

import javax.swing.JButton;

public class GUIController implements ActionListener
{
	private GUIModel model;
	private GUIView view;
	private Player human, dealer;
	private int bet = 0;
	private boolean betPlaced = false;
	private boolean stay = false;
	private boolean hit = false;
	
	public GUIController(Game newGame) {
		model = new GUIModel(newGame);
		view = new GUIView();
		human = model.game.getHuman();
		dealer = model.game.getDealer();
		
		this.view.registerBetListener(new betListener());
		
		model.runGame(this);
	}
	
	public void updateNarrator(String text) {
		view.updateNarrator(text);
	}
	
	public class betListener implements ActionListener{

		@Override
		public void actionPerformed(ActionEvent e)
		{
			JButton btn = ((JButton)(e.getSource()));
			if(btn.getText().compareTo("All in") == 0) {
				bet = model.getChips();
				view.setBetText("$" + bet);
			}else if(btn.getText().compareTo("Clear") == 0){
				view.setBetText("$0");
				bet = 0;
			}else if(btn.getText().compareTo("Bet") == 0) {
				//model.updateBet(bet);
				if(model.game.intValid(bet) == true ) {
					model.game.playSound(7);
					betPlaced = true;
					model.updateBet(bet);
					//debug lines
//					System.out.println("Bet betloop after updateBet getBet: " + model.getBet());
//					System.out.println("model playerChips: " + model.getChips());
				}
			}else if(btn.getText().compareTo("Hit") == 0){
				hit = true;
			}else if(btn.getText().compareTo("Stay") == 0) {
				stay = true;
			}else{
				model.game.playSound(6);
				bet = Integer.parseInt(btn.getText());
				view.setBetText("$" + btn.getText());
			}
		}

		
	}
	
	
	//this method will return the bet chosen by the user
	public int getPlayerBet()
	{
		return model.getBet();
	}
	
	//this method is responsible for stopping the bet loop inside Game
	public boolean betPlaced()
	{
		return betPlaced;
	}
	
	//this method used to set betPlaced to false from Game(Class)
	public void resetBetPlaced() {
		betPlaced = false;
	}
	
	@Override
	public void actionPerformed(ActionEvent e)
	{
		// TODO Auto-generated method stub
		
	}

	public void disableHitnStay(int round)
	{
		if(round == 1) {
			//activate all betting related buttons
			view.bet.setEnabled(true);
			view.bet10.setEnabled(true);
			view.bet20.setEnabled(true);
			view.bet50.setEnabled(true);
			view.bet100.setEnabled(true);
			view.betAll.setEnabled(true);
			view.clear.setEnabled(true);
			//enable hit and stay
			view.hit.setEnabled(false);
			view.stay.setEnabled(false);
		}else {
			//deactivate all betting related buttons
			view.bet.setEnabled(false);
			view.bet10.setEnabled(false);
			view.bet20.setEnabled(false);
			view.bet50.setEnabled(false);
			view.bet100.setEnabled(false);
			view.betAll.setEnabled(false);
			view.clear.setEnabled(false);
			//enable hit and stay
			view.hit.setEnabled(true);
			view.stay.setEnabled(true);
		}
	}

	//this method will update the first dealer card in GUIView
	public void updateDealers1st(int row, int col)
	{
		view.updateDealer1st(row, col);
	}

	//this method will update the first dealer card in GUIView
	public void showDealers2nd(int row, int col)
	{
		view.updateDealer2nd(row, col);
	}
	
	//this method will the players first two cards
	public void updatePlayerHand(int row1, int col1, int row2, int col2)
	{
		view.updateStartingHand(row1,col1, row2, col2);
	}

	//this method will call updatPanel which will refresh the player stats 
	//in the GUI
	public void updateStats(int wins, int loss, int draws) {
		//System.out.println("updateStats chips: " + model.getChips() +
		//		" updateStats model getbet: " + model.getBet());
		view.updatePlayerPanel(wins, loss, draws, model.getChips());
	}
	
	public void makeChoice(CardDeck deck) {
		//1 - win/stay, 2 - loss
		
		//System.out.println("Would you like to Hit (Y/N): ");
		while(stay == false) {
		//this try catch block is used to slow down loop and wait for user response
			try {TimeUnit.MILLISECONDS.sleep(30);}
			catch (InterruptedException e)
			{e.printStackTrace();}
			
			if(hit == true) {
				model.game.playSound(3);
				hit = false;
				human.hit(deck);
				Card dealt = human.getHand().getDealtCard();
				view.hit(dealt.getRow(), dealt.getCol());
				//debug line
				//check for 21 if busted resolve
				if(human.getHand().handValue() > 21) {
					updateNarrator("Sorry you have gone over. Your total is: " 
										+ human.getHand().handValue());
					return;
				}
				//System.out.println(human.playerHand.toString());
				//System.out.println("Would you like to Hit (Y/N): ");
			} else if(stay == true){
				//debug line
				//System.out.println("You stay.");
			}
		}
	}

	public boolean playAgain()
	{
		return view.playAgain();
	}

	public int getChips()
	{
		return model.getChips();
	}

	public void addChips(int winnings) {
		model.addChips(winnings);
	}

	//this method is used for returning the second bet value from GUIModel
	public int getSecondBet()
	{
		return model.getSecondBet();
	}

	public void resetTable()
	{
		view.resetTable();
		resetBetPlaced();
		model.resetBet();
		disableHitnStay(1);
		bet = 0;
		view.setBetText("$0");
		stay = false;
	}

	//this method will call the gameOver method in GUIView
	//to let user know that have run out of chips and the game is over
	public void gameOver()
	{
		view.gameOver();
		
	}


}

