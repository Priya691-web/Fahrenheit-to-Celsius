

import java.util.Scanner;

public class FToC {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int f = scan.nextInt();
		
	    double c = (f - 32) * 5/9f;
		
		System.out.printf("%.4f",c);	
		}

}

