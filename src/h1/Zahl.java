package h1;

public class Zahl {
	public boolean even, small, positive;
	public int num;
	
	//public Zahl(int a) {
	//	num=a;
	//}					// das wäre der Konstruktor aber den sollten wir nicht machen
	
	public void setEven() {
		if (num%2 == 0) {
			even=true;
		}else {even=false;}
	}
	
	public void setPositive() {
		if (num>0) {
			positive = true;
		}else {positive=false;}
	}
	
	public void setSmall() {
		if (num<100) {
			small=true;
		}else {small=false;}
	}

}
