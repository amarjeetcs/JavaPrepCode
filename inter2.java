@FunctionalInterface
interface inter2 {
	void run();
}

class Test{
	public static void main(String[] args) {
		inter2 i=()->System.out.println("i am running");
		i.run();
	}
		
	}