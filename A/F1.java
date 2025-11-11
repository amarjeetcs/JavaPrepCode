interface F1 {
	void run();

}

interface F2{
	void run();
	
}

class Child implements F1,F2{

	@Override
	public void run() {
		System.out.println("i am runing");
	}
	
	public static void main(String[] args) {
		Child c=new Child();
		c.run();
	}
	
	
}