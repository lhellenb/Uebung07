package h2;

import java.util.Arrays;

public class H2_main {
	public static void main(String[] args) {
		int[] d= {1,2,3,4};
		int[] e= {1,2,3,4};
		System.out.println(Arrays.toString(change(d,e,3,2)));
		
	}
	
	
	public static int[] change(int[] a, int[] b, int start, int end) {
		if (end>start) {
			if (Arrays.compare(a, b) != 0) {
				int[] c = a;
				return c;
				}
			else if (Arrays.compare(a, b)==0) {
			  Arrays.sort(a);
			  int[] c = Arrays.copyOfRange(a, start, end);
			  return c;
				}
			}else {
			int[] c= {};
			return c;}
		
		return b;
		}
		
}
