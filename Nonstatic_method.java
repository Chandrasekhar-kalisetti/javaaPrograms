package Basic;

public class Nonstatic_method {
	
	void sub()
	{
		System.out.println("this is non static method");
	}

	public static void main(String[] args) 
	{

		
		Nonstatic_method a1 = new Nonstatic_method();
		a1.sub();
		

	}

}
