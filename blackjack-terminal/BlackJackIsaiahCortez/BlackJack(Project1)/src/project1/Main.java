package project1;

import java.util.Scanner;

public class Main
{
	final String dealerName = "Dealer";

	public static void main(String[] args)
	{
		Game blackJack = new Game();
		Scanner scan = new Scanner(System.in);
		boolean valid =  true;
		
		System.out.println("*************\n* BLACKJACK *\n*************");
		
		blackJack.getPlayerName();
		while(valid) {
		blackJack.gameStart();
		valid = blackJack.playAgain();
		blackJack.reset();
		}
		blackJack.showStats();
	}


}
