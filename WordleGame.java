public class WordleGame {
	private int guessesLeft;
	private boolean solved;
	private String word;
	
	WordleGame(String secret) {
		guessesLeft = 6;
		solved = false;
		word = secret;
	}
	
	public int getGuessesLeft() {
		return guessesLeft;
	}
	
	public boolean isSolved() {
		return solved;
	}
	
	public boolean isOver() {
		if (solved == true || guessesLeft == 0) {
			return true;
		}
		return false;
	}
	
	public String guess(String w) {
		String guess = "";
		if (isOver() == true) {
			return "GAME OVER";
		}
		
		for (int i = 0; i < w.length(); i++) {
			if (w.substring(i,i+1).equals(word.substring(i,i+1))) {
				guess += "G";
		} else if (word.indexOf(w.substring(i,i+1)) >= 0) {
			guess += "Y";
		} else {
			guess += "-";
		}
		
	}
	guessesLeft--;
	if (guess.equals("GGGGG")) {
		solved = true;
	}
	return guess;
	}

}
