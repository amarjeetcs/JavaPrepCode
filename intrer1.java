
@FunctionalInterface
interface inter1 {
	// SAM single abstract method
	void run();
}

class Test implements inter1{
	
	public void run() {
		System.out.println("i am running1");
	}
	
}

class Run{
public static void main(String[] args) {
	inter1 i=new inter1() {
		
		@Override
		public void run() {
			System.out.println("i am running1");
			
		}
	};
	i.run();
		
	}
}