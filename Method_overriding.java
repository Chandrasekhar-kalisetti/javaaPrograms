package Basic;

class Parent{
	
	void login()
	{
		System.out.println("Login_parent");
	}
	
	
}

class parent2 extends Parent
{
	void login()
	{  super.login();
		System.out.println("Parent2");
	}
	}


public class Method_overriding extends parent2{
	
	void login()
	{
		super.login();
		System.out.println("LOGIN_Child");
		
		
	}

	public static void main(String[] args) 
	{
		Method_overriding M1 = new Method_overriding();
		M1.login();
		

	}

}
