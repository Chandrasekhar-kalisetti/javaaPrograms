package Basic;

import java.util.Scanner;

public class Area {

	 final static double pie = 3.14;
	
	public static void main(String[] args) 
	{
	
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter radius of circle");
		double r = s1.nextDouble();
		
		double area = pie*r*r;
		
		System.out.println("Area of ci1rcle is "+area);
		
	}

}
