package Basic;

import java.util.Scanner;
import java.lang.*;

public class Math_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc = new Scanner(System.in);
		int x= sc.nextInt();
		int y = sc.nextInt();
		double z = sc.nextDouble();
		int a= sc.nextInt();
		System.out.println("Add of 2 number"+Math.addExact(x,y));
		System.out.println("Sub of 2 number"+Math.subtractExact(y,x));
		System.out.println("Multiple of 2 numbers"+Math.multiplyExact(x, y));
		System.out.println("Div of 2 numbers"+Math.divideExact(x, y));
		System.out.println("Max value in 2 numbers"+Math.max(x, y));
		System.out.println("min value in 2 numbers"+Math.min(x, y));
		System.out.println("Sqrt value in number"+Math.sqrt(x));
		System.out.println("Absolute value in  number"+Math.abs(z));
		System.out.println("Random number "+Math.random());
		
	}

}
