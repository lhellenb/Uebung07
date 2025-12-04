package p1;

public class P1_main {
	public static void main(String[] args) {
		int z1=5;
		int n1=4;
		int z2=3;
		int n2=2;
		multFrac(z1,n1,z2,n2);
		
		Bruch a = new Bruch(5,4);
		Bruch b = new Bruch(3,2);
		
		multFrac(a,b);
		
	}
	
	public static void multFrac(int z1, int n1, int z2, int n2) {
		int z;
		int n;
		z=z1*z2;
		n=n1*n2;
		System.out.println(z+":"+n);
		}
	
	public static void multFrac(Bruch a, Bruch b) {
		multFrac(a.z,a.n,b.z,b.n);
	}

}
