package Basic;

import java.util.Arrays;

public class WAP_Compare_2Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int rollno[] = new int[4];
		int rollno1[] = new int[4];
		rollno[0] = 90;
		rollno[1] =40;
		rollno[2]=98;
		rollno[3]=70;
		rollno1[0] = 90;
		rollno1[1] =40;
		rollno1[2]=98;
		rollno1[3]=70;
		
		boolean b1 = Arrays.equals(rollno, rollno1);
		System.out.println("comparing 2 arrays values are ---->"+b1);
		

	}

}
