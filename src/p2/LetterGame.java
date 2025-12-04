package p2;

public class LetterGame {
	public String keyString = new String("FRANZ JAGT IM KOMPLETT VERWAHRLOSTEN TAXI QUER DURCH BAYERN");
	public String word = new String("");
	public int[] a;
	
	public LetterGame() {
		
	}
	
	
	public void setWord(int[] a) {
		for(int i=0; i<= a.length-1;i++) {
			word=word+keyString.charAt(a[i]);
		}
	}
	

}
