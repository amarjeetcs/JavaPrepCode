public final class FinalDemo {

	 void change() {
		System.out.println("i am chaning my car");
	}

}

class A extends FinalDemo {
	void change() {
		super.change();
		System.out.println("i am changin my bike");
	}

	public static void main(String[] args) {
		A f = new A();
		f.change();
	}
}