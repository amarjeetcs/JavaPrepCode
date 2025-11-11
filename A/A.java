public class A {
	int age = 24;
	String name = "Rafia";
	String city = "Bangalore";
	String country = "India";

	void run() {
		System.out.println("i am runing");
	}

	void eat() {
		System.out.println("i am eating");
	}

	void doingJob() {
		System.out.println("i am working form 10PM to 10PM");
	}

	void sleep() {
		System.out.println("i a sleeping");
	}
}
class B extends A{
	void something()
	{
		System.out.println("i am doing something");
	}
	public static void main(String[] args) {
		B a = new B();
		System.out.println(a.age);
		System.out.println(a.name);
		System.out.println(a.city);
		System.out.println(a.country);
		
		
		a.run();
		a.eat();
		a.sleep();
		a.doingJob();
		a.something();	
	
	}
}