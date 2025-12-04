package h3;

public class Mensch {
	public String name;
	public int gebJahr, alter;
	
	public Mensch() {
	}
	

	public void setName(String s) {
		name = s;
	}
	
	public void setGebJahr(int a) {
		gebJahr=a;	
	}
	
	public void setAlter() {
		alter=2025-gebJahr;
	}
	
	public String getName() {
		return name;
	}
	
	public int getGebJahr() {
		int c;
		c=gebJahr;
		return c;
	}
	
	public int getAlter() {
		return alter;
	}
}
