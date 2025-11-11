interface InterfaceDemo {
	void m1();

    void m2();

	default void default_method() {
		System.out.println("Default method");
	}

	static void static_method() {
		System.out.println("This is static method...");
	}
	
	

}

class B implements InterfaceDemo {
	public void m1() {
		System.out.println("calling m1() of interface...");
	}
	

	public void m2() {
		System.out.println("calling m2() of interface...");
	}
	
	public static void main(String[] args) {
		B b = new B();
		b.m1();
		b.m2();
		b.default_method();
		InterfaceDemo.static_method();
	}
//two interface have two method with same signature then how you will implements in class


	

}