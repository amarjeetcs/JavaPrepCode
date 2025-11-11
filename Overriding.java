
public class Overriding {

	 void show(int x, String s) {
		System.out.println("i am amarjeet from Overriding classs");
	}

}

class B extends Overriding{
	 void show(int x, String s) {
		super.show(10,"amarjeet");
		System.out.println("i am amarjeet from B class");
	}
}

class Xyz extends Overriding {
	void show(int x, String s) {
		
		System.out.println("i am in extended method from xyz");
	}

	public static void main(String[] args) {

		B x = new B();
		x.show(10, "a");
		

	}
}
