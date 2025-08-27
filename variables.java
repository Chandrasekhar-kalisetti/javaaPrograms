package Basic;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class variables {
	
	double pie = 3.14;// non-static global variable.
	static int b =10;
	final int c = 100;
	
	static void add()
	{
		int a = 20; // local variable
		System.out.println(a);
	}


	public static void main(String[] args)
	{
		System.out.println(b);
		
		variables b = new variables(); //calling non-satic variable with object creation
		
		System.out.println(b.pie);
		
		add();
		
		System.out.println(b.c);
	}

}
