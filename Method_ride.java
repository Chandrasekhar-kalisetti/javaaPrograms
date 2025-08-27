package Basic;

class method{
	
	void login() {
		
		System.out.println("login with mail id");
	}
void login(int a) {
		
		System.out.println("login with emp id");
	}
	
}


public class Method_ride extends method{

	void login() 
	{
		super.login();
		super.login(1);
		System.out.println("login with mobile number");
		
	}
	
	public static void main(String[] args)
	{
		Method_ride ob = new Method_ride();
		ob.login();		
	
	}

}
