
@FunctionalInterface
interface intrer {
	// SAM single abstract method
	void run();
}
class Test{
	public static void main(String[] args) {
		intrer h=()->System.out.println("i am runing");	
		h.run();
		
	}
}
