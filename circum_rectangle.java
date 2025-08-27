package Basic;

import java.util.Scanner;

public class circum_rectangle {

	public static void main(String[] args) 
	{
		Scanner s1 = new Scanner(System.in);
		//area a = 1/2*h*b;
		 
		System.out.println("Enter length of rectangle");
		double l = s1.nextDouble();
		System.out.println("Enter width of rectangle");
		double w = s1.nextDouble();
		
		double cimrcu = (2*l)+(2*w);
		
		System.out.println("circumfrence of rectangle "+cimrcu);
		

	}

}
