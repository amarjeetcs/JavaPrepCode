public class A1{
	void x()
	{
	System.out.println("I am inside the a class x");
	}
}

class B extends A1{

	void x()
	{
	System.out.println("I am inside the child class B");
	}
}
class Main{
	public static void main(String[] args)
	{

	 A1 b=new B();
	 b.x();
	
	}
}