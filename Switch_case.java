package Basic;

import java.util.Scanner;

public class Switch_case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		System.out.println("press 1 for chrome");
		System.out.println("press 2 for fire fox");
		System.out.println("press 3 for edge");
		int scanner_selection = sc.nextInt();
		switch(scanner_selection)
		{
		case 1: System.out.println("Launch chrome browser");
		break;
		case 2: System.out.println("Launch fire fox browser");
		break;
		case 3: System.out.println("Launch edge");
		break;
		default: System.out.println("sorry you are selected wrong browser");
		}
	}

}
