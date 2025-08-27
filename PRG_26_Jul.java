package Basic;

import java.util.Arrays;

public class PRG_26_Jul {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//find out the average value of int data type 17,35,81,42
		int nos[] = new int[4];
		nos[0] = 17;
		nos[1] = 35;
		nos[2] = 81;
		nos[3] = 42;
		double sum=0;
		
		for(int i=0;i<nos.length;i++)
		{
			sum = sum + nos[i];
		}
		
		double avg = sum/nos.length;
		System.out.println("Array values--->"+Arrays.toString(nos));
		System.out.println("avg of array -->"+avg);
		
	}

}
