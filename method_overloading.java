package Basic;

public class method_overloading {

	void add()
	{
		System.out.println("hello");
	}
	
 static void add(int a)
	{
		
	 System.out.println("method1");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		method_overloading a = new method_overloading();
		a.add();
		add(1);

	}

}
