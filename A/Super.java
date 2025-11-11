public class Super {

	void run() {
		System.out.println("i am runing from class Super");
	}
}

class A extends Super {
	void eat() {
		System.out.println("i am eating from class A");
	}
}

class B extends A {
	void sleep() {
		System.out.println("i am sleeping in class B");
	}
}

class C extends B {
	void walking() {
		System.out.println("i am walking in class C");
	}
}

class D extends C {
	void bark() {
		System.out.println("my dog is barking in class D");
	}

	public static void main(String[] args) {
		D d = new D();
		d.bark();
		d.walking();
		d.sleep();
		d.eat();
		d.run();
		
		Super c=new Super();
		c.run();
	}
}
