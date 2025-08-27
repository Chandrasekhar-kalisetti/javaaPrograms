package Basic;

import java.util.Scanner;

public class ODD_OR_EVEN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a value");
		int a = sc.nextInt();
		
		if(a%2 == 0)
		{
			System.out.println("Even number"+a);
		}
		
		else
		{
			System.out.println("Odd number"+a);
		}
	}

}
