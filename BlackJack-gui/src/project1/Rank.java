package project1;

public enum Rank
{
	ACE("Ace", 11, 13), TWO("Two", 2, 1), THREE("Three", 3, 2), FOUR("Four", 4, 3), FIVE("Five", 5, 4), SIX("Six", 6, 5), 
            SEVEN("Seven", 7, 6), EIGHT("Eight", 8, 7), NINE("Nine", 9, 8), TEN("Ten", 10, 9), JACK("Jack", 10, 10),
            QUEEN("Queen", 10, 11), KING("King", 10, 12);


	String face;
	int value;
	int index;
	Rank(String string, int val, int i)
	{
		face = string;
		value = val;
		index = i;
	}

	public String toString(){
		return face;
	}

}
