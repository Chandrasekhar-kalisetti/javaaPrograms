package Basic;

class demo1
{ demo1(){
	System.out.println("Hello");
}
	}
class demo2 extends demo1
{
	demo2()
	{
		System.out.println("Chandu");
	}
	}
class demo3 extends demo2{
	
	demo3()
	{ super();
		System.out.println("I LOVE YOU");
	}
	
}

public class Super_CS_nonParameterized {

	public static void main(String[] args) {
		new demo3();

	}

}
