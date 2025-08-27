package Basic;

import java.util.Scanner;

public class Arthmetic_Operations {

	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first value");
		int a = sc.nextInt();
		System.out.println("Enter second value");
		int b = sc.nextInt();
		int sum = a+b;
		System.out.println("sum of 2 values "+sum);
		long sub = a-b;
		System.out.println("sub of 2 value "+sub);
		double div= a/b;
		System.out.println("div of 2 value "+div);
		double mul = a*b;
		System.out.println("mul of 2 value "+mul);
		double mod = a%b;
		System.out.println("mod of 2 value "+mod);
		

	}

}
