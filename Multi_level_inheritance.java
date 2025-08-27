package Basic;

/*class level1{
	  void M1(){
		System.out.println("this is level1 MSG");
	}
}
class level2 extends level1{
   void M2() {
		System.out.println("this is level2 MSG");
	}

  class level3 extends level2{
	   void M3() {
			System.out.println("this is level2 MSG");
		}
  }
public class Multi_level_inheritance {
	
	}
	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		level3 ob = new level3();
		ob.M1();
		ob.M2();
		ob.M3();


	}
  }
*/
class Shape {
	   public void display() {
	      System.out.println("Inside display");
	   }
	}
	class Rectangle extends Shape {
	   public void area() {
	      System.out.println("Inside area");
	   }
	}
	class Cube extends Rectangle {
	   public void volume() {
	      System.out.println("Inside volume");
	   }
	}
	public class Multi_level_inheritance
	{
	   void m1() {
		   System.out.println("plan");
	   }
	   
		
	   public static void main(String[] arguments) {
		   Multi_level_inheritance m = new Multi_level_inheritance();
		   
	   }
	}