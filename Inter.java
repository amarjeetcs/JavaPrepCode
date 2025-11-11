public interface Inter {

	void run();

	void eat();

	void sleep();
}

class A implements Inter {

	@Override
	public void run() {
		System.out.println("i am running");

	}

	@Override
	public void eat() {
		System.out.println("i am eating");

	}

	@Override
	public void sleep() {
		System.out.println("i am sleeping");

	}
	
	public static void main(String[] args) {
		A a=new A();
		a.eat();
		a.run();
		a.sleep();
		
	}

}
