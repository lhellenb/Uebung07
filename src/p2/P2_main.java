package p2;

public class P2_main {
	public static void main(String[] args) {
		LetterGame game = new LetterGame();
		
		int[] a= {14,2,0,0,19,19};
		game.setWord(a);
		System.out.println(game.word);
	}

}
