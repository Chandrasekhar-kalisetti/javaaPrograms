package Basic;

import javax.swing.text.AttributeSet.CharacterAttribute;

public class String_FUN {

	public static void main(String[] args) {
		
		String A = "chandu";
		String name = new String("RAM");
		System.out.println(A.length());
		System.out.println(A.charAt(2));
		System.out.println(A.charAt(0));
		System.out.println(A.toUpperCase());
		System.out.println(name.toLowerCase());
		System.out.println();
		
				
		
		/*for(int i = 0;i<=5;i++)
		{
			char a1 = A.charAt(i);
			System.out.print(a1);
			//System.out.println(a1);
		}
		*/
		for(int j=5;j>=0;j--)
		{
			char C = A.charAt(j);
			System.out.println(C);
		}

	}

}
