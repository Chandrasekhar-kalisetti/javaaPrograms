package Basic;

public class Nesterd_if {

	public static void main(String[] args) {
	;
		// TODO Auto-generated method stub
/*
		
	*/
		String G1 = "Male";
		int Mage = 70;	
		//String G2 = "Female";
		
		
		if(G1=="Female")
		{
			System.out.println("Free travelling for ladies");
			
		}
		
		else if(G1=="Male")
		{
			if(Mage>=13 && Mage<=59) 
			{
				System.out.println("Full fair for the person");
			}
			
			else if(Mage<=12)
			{
				System.out.println("Half fair for the children");
			}
			
			else
			{
				System.out.println("Free travel for seniour citizens");
				
			}
			
		}
		
		
	}

}
