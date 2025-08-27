package Basic;

public class Array_Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int oldarr[] = new int[3];
		oldarr[0] = 10;
		oldarr[1] = 20;
		oldarr[2] = 30;
		
		int newarr[] = new int[3];
		for(int i=0,j=2;i<oldarr.length;i++,j--)
		{
			newarr[j] = oldarr[i];
			
		}
		System.out.println();
	}

}
