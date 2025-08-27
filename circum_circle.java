package Basic;

import java.util.Scanner;

public class circum_circle {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stubScanner sc = new Scanner(System.in);
		Scanner sc = new Scanner(System.in);
		final double pie = 3.14;
		System.out.println("Enter radius of circle");
		double r= sc.nextDouble();
		double circum = 2*pie*r;
		System.out.println("circumferance of circle "+circum);


	}

}
