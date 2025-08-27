package Basic;

import java.util.Arrays;
import java.util.Scanner;

public class WAP_Array_Scanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int Exam[] = new int[4];
		Scanner Sc = new Scanner(System.in);
		
		for(int i=0;i<Exam.length;i++) 
		{
			Exam[i] = Sc.nextInt();
		}
		
		System.out.println(Arrays.toString(Exam));
	}

}
