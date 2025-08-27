package Basic;

public class Constructor {
	
	Constructor()
	{
		System.out.println("constructor1");
	}
	
	Constructor(int a)
	{
	
		System.out.println("constructor2");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		new Constructor();
		new Constructor(1);
		
	}

}
