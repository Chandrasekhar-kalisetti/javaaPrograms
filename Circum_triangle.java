package Basic;

import java.util.Scanner;

public class Circum_triangle {

	public static void main(String[] args)
	{
		
		Scanner s1 = new Scanner(System.in);
		//area a = 1/2*h*b;
		 
		System.out.println("Enter side a of triangle");
		double a = s1.nextDouble();
		System.out.println("Enter side b of triangle");
		double b = s1.nextDouble();
		System.out.println("Enter side c of triangle");
		double c = s1.nextDouble();
		double circum = a+b+c;
		
		System.out.println("circum of triangle "+circum);
		

	}

}
