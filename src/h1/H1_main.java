package h1;

public class H1_main {
	public static void main(String[] args) {
		Zahl b = new Zahl();
		b.num =45;
		
		b.setEven();
		b.setPositive();
		b.setSmall();
		
		System.out.println(b.even + " " + b.positive + " " + b.small);
		
	}

}
