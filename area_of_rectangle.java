package Basic;

import java.util.Scanner;

public class area_of_rectangle {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter length of rectangle");
		double l= sc.nextDouble();
		System.out.println("Enter width of rectangle");
		double w = sc.nextDouble();
		double area = l*w;
		System.out.println("Area of Rectangle "+area);

	}

}
