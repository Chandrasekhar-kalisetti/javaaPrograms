package Basic;

import java.util.Scanner;

public class area_of_trep {

	public static void main(String[] args)
	{

		Scanner s1 = new Scanner(System.in);
		//area  𝑨=½ (𝒂 + 𝒃)𝒉. ;
		 
		System.out.println("Enter side A of Trepizum");
		double a = s1.nextDouble();
		System.out.println("Enter side B of Trepizum");
		double b = s1.nextDouble();
		
		System.out.println("Enter height of Trepizum");
		double h = s1.nextDouble();
		
		double area = (1%2*(a+b))*h;
		
		System.out.println("araea of Trepizum "+area);

	}

}
