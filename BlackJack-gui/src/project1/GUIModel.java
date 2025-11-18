package project1;

public class GUIModel
{
	//private CardDeck gameDeck;
	private int wins, losses, draws;
	private int playerChips;
	private int firstBet = 0;
	private int secondBet = 0;
	public Game game;
	
	public GUIModel(Game newGame) {
		game = newGame;
		playerChips = game.getHuman().getChips();
	}
	
	//this method is responsible for running the game loop
	public void runGame(GUIController control) {
		boolean valid = true;
		game.playSound(5);
		
		while(valid && playerChips > 0) {
			game.gameStart(control);
			valid = control.playAgain();
				if(valid) {
					game.reset();
					control.resetTable();
				}
			}
		if(playerChips == 0) {
			game.playSound(4);
			control.gameOver();
		}
		System.exit(0);
	}
	
	//this method will keep the player bet updated from the 2 betting rounds
	public void updateBet(int newBet) {
		//compoundBet = newBet;
		if(firstBet >=10) {
			//System.out.println("model secondbet: " + secondBet);
			//System.out.println("model if() newBet:" + newBet);
			secondBet = newBet;
			playerChips -= secondBet;
		}else {
			//System.out.println("model firstbet: " + firstBet);
			//System.out.println("model else() newBet:" + newBet);
			firstBet = newBet;
			playerChips -= firstBet;
		}
	}
	
	//this method will reset the current bet to zero
	public void resetBet() {
		firstBet = 0;
		secondBet = 0;
	}

	//this method will return the current bet placed by user
	public int getBet()
	{
		return firstBet + secondBet;
	}
	
	//this method will add to the players chip pile
	public void addChips(int winnings) {
		playerChips += winnings;
	}

	public int getChips()
	{
		return playerChips;
	}

	public int getSecondBet()
	{
		// TODO Auto-generated method stub
		return secondBet;
	}
}

