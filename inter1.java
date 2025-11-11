@FunctionalInterface
interface inter1{
	void run();
	
	static void eat()
	{
	System.out.println("this is satatic");
	}
	default void eat1()
	{
	System.out.println("this is satatic");
	}    
}

