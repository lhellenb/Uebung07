package h3;

public class H3_main {
	public static void main(String[] args) {
		Mensch b= new Mensch();
		
		b.setName("Laura");
		b.setGebJahr(2003);
		b.setAlter();
		
		System.out.print(b.getName()+" "+b.getGebJahr()+" "+b.getAlter());
		
		
	}
}
