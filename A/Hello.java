
@FunctionalInterface
interface Hello {
	void run();

}
class B implements Hello{
	public void run()
	{
		System.out.println("i am running");
	}
}

class Test{
	public static void main(String[] args) {
		B b=new B();
		b.run();
	}
}