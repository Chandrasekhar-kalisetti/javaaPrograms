package Basic;
import java.util.Scanner;

class m1{
	
	int x=100, y=20,total;
	void add(int x, int y) {
		
		this.x=x;
		this.y=y;
		total = x+y;
		System.out.println("Addition of This variables-->"+total);
		
	}
	
	
}

public class This_keyWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		m1 ob =new m1();
		Scanner sc = new Scanner(System.in);
		ob.add(100,200);

	}

}
