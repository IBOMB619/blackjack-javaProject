//created by Isaiah Cortez
package project1;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dialog.ModalityType;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.text.DefaultCaret;

import project1.GUIController.betListener;

public class GUIView extends JFrame implements ActionListener
{
	private static final long serialVersionUID = 1L;
	private JLabel label;
	private JFrame frame;
	private JPanel centerP, northP, eastP, southP, westP;
	private Color myColor = new Color(12,137,37);
	
	//these buttons and textfield belong to the betting(EAST)panel
	public JButton bet10, bet20, bet50, bet100, betAll, clear;
	public JButton bet, hit, stay;
	private JTextField betAmount;
	private JTextArea narrator;
	private JScrollPane scroll;
	
	//these labels are used in the WEST panel (PLAYERINFO)
	private String userName = "";
	private JLabel playerChips;
	private JLabel playerStats;
	
	//this will create the card Images from the sprites sheet
	//then store them into a 2d array
	private BufferedImage[][] cardDeck = makeCardVisuals();

	//dealer cards imgs and jlabels
	public BufferedImage dealerCard1, dealerCard2;
	private JLabel playerLabel;
	private JLabel card1, card2;
	
	//player cards imgs and jlabels
	private JLabel playerCard1Lbl, playerCard2Lbl;
	public BufferedImage playerCard1, playerCard2;	
	
	//this constructor will ask the user for thei name first
	//then will create a new JFrame and then call the addPanels method
	//then show newly built UI
	public GUIView() {
		askForName();
		frame = new JFrame();
		frame.setLayout(new BorderLayout(1,1));
		addPanels(frame);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.setTitle("BlackJack!");
		frame.setSize(950, 650);
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
	

	//this method is to create a panel that will prompt the user
	//for their name and will only close once a name has been given
	private void askForName()
	{
			try{
				userName = JOptionPane.showInputDialog("Please enter your name:");
				if(userName.compareTo("") == 0) {
					askForName();
				}
			}catch(NullPointerException ex) {
				//if no username is inputed and left blank nullpointer exception
				//will be caught
				askForName();
			}
		
	}
	
	//this method will create a JOptionPane that will prompt the user
	//if they would like to play again
	public boolean playAgain()
	{
		String msg = "Another Hand?";
		
		int choice = JOptionPane.showInternalConfirmDialog(null, msg, "Well..." ,JOptionPane.YES_NO_OPTION);
		
		if(choice == JOptionPane.YES_OPTION) {
			return true;
		}
		
		return false;
	}

	//this method is used to create/add panels onto the JFrame
	public void addPanels(JFrame frame) {
		northP = new JPanel();
		eastP = new JPanel();
		southP = new JPanel();
		westP = new JPanel();
		centerP = new JPanel();
		
		centerP.setBackground(myColor);
		centerP.setBorder(BorderFactory.createTitledBorder("Dealer"));
		
		northP.setBackground(Color.black);
		eastP.setBorder(BorderFactory.createTitledBorder("Overview"));
		eastP.setLayout(new GridLayout(4,1,1,1));
		eastP.setBackground(myColor);
		
		westP.setPreferredSize(new Dimension(200,200));
		westP.setBorder(BorderFactory.createTitledBorder("Player Stats"));
		westP.setBackground(myColor);
		
		southP.setPreferredSize(new Dimension(200,180));
		southP.setBorder(BorderFactory.createTitledBorder("Player"));
		southP.setBackground(myColor);
		
		westPanelMaker(westP);
		northPanelMaker(northP);
		eastPanelMaker(eastP);
		southPanelMaker(southP);
		centerPanelMaker(centerP);
		

		frame.add(centerP, BorderLayout.CENTER);
		frame.add(northP, BorderLayout.NORTH);
		frame.add(eastP, BorderLayout.EAST);
		frame.add(southP, BorderLayout.SOUTH);
		frame.add(westP, BorderLayout.WEST);
	}
	
	public void westPanelMaker(JPanel panel) {

		playerLabel = new JLabel(userName);
		playerLabel.setFont(new Font("Verdana", Font.BOLD, 15));
		playerStats = new JLabel("Wins: 0 Losses: 0 Draws: 0");
		playerStats.setFont(new Font("Verdana", Font.BOLD, 11));
		playerChips = new JLabel("Chips:$0");
		playerChips.setFont(new Font("Verdana", Font.BOLD, 17));
		
		panel.add(playerLabel);
		panel.add(playerStats);
		panel.add(playerChips);
		
	}
	
	//this method is responsible for creating the dealer picture panel
	public void centerPanelMaker(JPanel panel) {
		//set card back place holders onto table
		dealerCard1 = getCardVisuals(cardDeck,1,0);
		dealerCard2 = getCardVisuals(cardDeck,1,0);
		card1 = new JLabel(new ImageIcon(dealerCard1.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		card2 = new JLabel(new ImageIcon(dealerCard2.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		
		panel.add(card1, BorderLayout.CENTER);
		panel.add(card2, BorderLayout.CENTER);
	}
	
	//this method is responsible for building the north panel
	public void northPanelMaker(JPanel panel) {
		JLabel dealerPic = new JLabel();
		ImageIcon imageIcon = new ImageIcon("dealer.png");
		Image image = imageIcon.getImage();
		//set the picture of the dealer
		Image newIMG = image.getScaledInstance(120, 120, java.awt.Image.SCALE_SMOOTH);
		imageIcon = new ImageIcon(newIMG);
		dealerPic.setIcon(imageIcon);
		
		panel.add(dealerPic);
		
	}
	
	//this method is responsible for building the east panel/betting panel
	//will also setup the narrator text area
	public void eastPanelMaker(JPanel panel) {
		narrator = new JTextArea(25,22);
		DefaultCaret caret = (DefaultCaret)narrator.getCaret();
		caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
		scroll = new JScrollPane(narrator);
		scroll.setAutoscrolls(true);
		JPanel btnPanel = new JPanel();
		btnPanel.setLayout(new GridLayout());
		
		narrator.append("Time for some rounds of BlackJack!");
		narrator.setEditable(false);
		panel.add(scroll, BorderLayout.NORTH);
		bet = new JButton("Bet");
		bet.setEnabled(false);
		hit = new JButton("Hit");
		hit.setEnabled(false);
		stay = new JButton("Stay");
		stay.setEnabled(false);
		betAmount = new JTextField("$0");
		betAmount.setEditable(false);
		panel.add(betAmount);
		
		bet10 = new JButton("10");
		bet20 = new JButton("20");
		bet50 = new JButton("50");
		bet100 = new JButton("100");
		betAll = new JButton("All in");
		clear = new JButton("Clear");
		JPanel bets = new JPanel();
		bets.setLayout(new GridLayout());
		bets.add(bet10);
		bets.add(bet20);
		bets.add(bet50);
		bets.add(bet100);
		bets.add(betAll);
		bets.add(clear);
		
		panel.add(bets, BorderLayout.CENTER);
		btnPanel.add(bet);
		btnPanel.add(hit);
		btnPanel.add(stay);
		panel.add(btnPanel, BorderLayout.SOUTH);
		
	}
	
	//this method is responsible for building the southpanel/player cards panel
	public void southPanelMaker(JPanel panel) {
		playerCard1 = getCardVisuals(cardDeck, 1, 0);
		playerCard2 = getCardVisuals(cardDeck, 1, 0);
		playerCard1Lbl = new JLabel(new ImageIcon(playerCard1.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		playerCard2Lbl = new JLabel(new ImageIcon(playerCard2.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		panel.add(playerCard1Lbl);
		panel.add(playerCard2Lbl);
	}
	
	//this method is responsible for creating all the card visuals
	//that are located on one sprite sheet
	public BufferedImage[][] makeCardVisuals() {
		//each card is 35W x 47H (PIXELS)
		final int width = 35;
		final int height = 47;
		final int rows = 4;
		final int cols = 15;
		BufferedImage bigImg = null;
		try
		{
			bigImg = ImageIO.read(new File("8BitDeckAssets.png"));
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		// The above line throws an checked IOException which must be caught.
		
		BufferedImage[][] sprites = new BufferedImage[rows][cols];

		for (int i = 0; i < rows; i++)
		{
		    for (int j = 0; j < cols; j++)
		    {
		        sprites[i][j] = bigImg.getSubimage(j * width, i * height, width, height );
		    }
		}
		return sprites;
	}
	
	//this method will return a card(BUFFEREDIMAGE) from the created array
	public BufferedImage getCardVisuals(BufferedImage[][] sprites, int row, int col) {
		return sprites[row][col];
	}
	
	//this method is to set the JTextField betAmount
	public void setBetText(String bet) {
		betAmount.setText(bet);
	}
	
	//this method will update the player stats and chips
	public void updatePlayerPanel(int wins, int loss, int draws, int chips) {
		playerStats.setText("Wins: " + wins + " Losses: " + loss + " Draws: " + draws);
		playerChips.setText("Chips:$" + chips);
	}
	
	//this method is used to update the narrator textarea
	//with the passed in strings
	public void updateNarrator(String text) {
		narrator.append(text);
	}
	
	//this method is for showing the dealers first card
	public void updateDealer1st(int row, int col)
	{
		dealerCard1 = getCardVisuals(cardDeck, row, col);
		card1.setIcon(new ImageIcon(dealerCard1.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
	}
	
	//this method will show the dealers second card 
	public void updateDealer2nd(int row, int col)
	{
		dealerCard2 = getCardVisuals(cardDeck, row, col);
		card2.setIcon(new ImageIcon(dealerCard2.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
	}
	
	//this method will refresh the cards in the players hand from the start
	//will turn the face down cards to the 2 new dealt cards
	public void updateStartingHand(int row1, int col1, int row2, int col2)
	{
		playerCard1 = getCardVisuals(cardDeck, row1, col1);
		playerCard2 = getCardVisuals(cardDeck, row2, col2);
		playerCard1Lbl.setIcon(new ImageIcon(playerCard1.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		playerCard2Lbl.setIcon(new ImageIcon(playerCard2.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
	}
	
	//this method is responsible for adding new cards onto UI when user 
	//chooses to hit 
	public void hit(int row, int col)
	{
		BufferedImage dealtCard = getCardVisuals(cardDeck,row,col);
		JLabel dealtCardLbl = new JLabel(new ImageIcon(dealtCard.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		southP.add(dealtCardLbl);
		southP.revalidate();
		southP.repaint();
	}
	
	//this method will be used to reset the table 
	public void resetTable()
	{
		//remove all components
		southP.removeAll();
		centerP.removeAll();
		//reset the player cards/labels
		playerCard1 = getCardVisuals(cardDeck, 1, 0);
		playerCard2 = getCardVisuals(cardDeck, 1, 0);
		playerCard1Lbl = new JLabel(new ImageIcon(playerCard1.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		playerCard2Lbl = new JLabel(new ImageIcon(playerCard2.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		southP.add(playerCard1Lbl);
		southP.add(playerCard2Lbl);
		//reset the dealer cards/labels
		dealerCard1 = getCardVisuals(cardDeck,1,0);
		dealerCard2 = getCardVisuals(cardDeck,1,0);
		card1 = new JLabel(new ImageIcon(dealerCard1.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		card2 = new JLabel(new ImageIcon(dealerCard2.getScaledInstance(120, 140, java.awt.Image.SCALE_SMOOTH)));
		centerP.add(card1, BorderLayout.CENTER);
		centerP.add(card2, BorderLayout.CENTER);
		//refresh and repaint the panels to update changes
		southP.revalidate();
		southP.repaint();
		centerP.revalidate();
		centerP.repaint();
	}

	public void gameOver()
	{
		JFrame loser = new JFrame();
		JOptionPane.showMessageDialog(loser, "You have run out of money. Leave my table!");
	}
	
	//this method will add actionListeners to all the buttons on the betting (EAST)Panel
	public void registerBetListener(GUIController.betListener listener) {
		bet10.addActionListener(listener);
		bet20.addActionListener(listener);
		bet50.addActionListener(listener);
		bet100.addActionListener(listener);
		betAll.addActionListener(listener);
		clear.addActionListener(listener);
		bet.addActionListener(listener);
		hit.addActionListener(listener);
		stay.addActionListener(listener);
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		// TODO Auto-generated method stub
		
	}

	
	
	
}


