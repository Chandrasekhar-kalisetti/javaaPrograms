package Basic;

import java.util.Scanner;

public class WAP_age_18 {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter voter age");
		int age = sc.nextInt();
		
		if(age>=18)
		{
			System.out.println("Eligible to vote - person age "+age);
		}

		else
		{
			System.out.println("Not Eligible to vote- person age"+age);
		}
	}

}
