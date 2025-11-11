class Hirarical {
	void show_h(int a, int b) {
		System.out.println("i am amarjeet...");
	}
}

class B extends Hirarical {
	void show_b(int a, int b) {
		System.out.println("i am empty...");
	}
}

class C extends Hirarical {
	void show_c(int a, int b) {
		System.out.println("i am hira singh...");
	}

	public static void main(String[] args) {

		B b = new B();
		b.show_b(1,3);
		b.show_h(1,5);
		
		C c=new C();
		c.show_c(2,5);
		c.show_h(3,5);
		
		Hirarical h=new Hirarical();
		h.show_h(3, 5);
		
	}
}