package Basic;

import java.util.Scanner;

public class Area_Triangle {

	public static void main(String[] args)
	
	{
		Scanner s1 = new Scanner(System.in);
		//area a = 1/2*h*b;
		 
		System.out.println("Enter height of triangle");
		double h = s1.nextDouble();
		System.out.println("Enter breath of triangle");
		double b = s1.nextDouble();
		
		double area = 1%2*b;
		
		System.out.println("araea of triangle "+area);
		

	}

}
