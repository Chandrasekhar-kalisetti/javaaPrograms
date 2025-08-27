package Basic;

import java.util.Arrays;

public class WAP_copy_oneArray_Toanother {

	public static void main(String[] args) 
	{
		double Esalary[] = new double[3];
		Esalary[0] = 145.9;
		Esalary[1] = 150.7;
		Esalary[2] = 209.7;
		
		double Msalary[] = new double[3];
		for(int i =0; i<Esalary.length;i++) 
		{
			Msalary[i] = Esalary[i];
		}
		System.out.println(Arrays.toString(Msalary));

	}

}
