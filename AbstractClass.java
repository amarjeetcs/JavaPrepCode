public abstract class AbstractClass {
	static int x = 10; //static variable
	final int y = 20;  //final variable

	abstract void run1();  //abstract method

	void run2() {   //Non-abstract method
		System.out.println("non abstract method..");
	}

	AbstractClass() {  //constructor
		System.out.println("this is constructor...");
	}

	{   //block
		System.out.println("this is block");
	}
	static {  //static block
		System.out.println("this is static block");
	}

	static void static_method() {  //static method
		System.out.println("this is static method");
	}

	final void final_method() {  //final method
		System.out.println("this is final method");
	}

}
class Amarjeet1 extends AbstractClass{

	@Override
	void run1() {
		System.out.println("this is abstract method");
	}
	
	public static void main(String[] args) {
		Amarjeet1 am=new Amarjeet1();
		System.out.println(am.y);
		System.out.println(AbstractClass.x);
		am.final_method();
		am.run2();
		am.run1();
		AbstractClass.static_method();
	}
}
