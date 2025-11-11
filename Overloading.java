class Overloading {
	
	public static void main(String[] args) {
		System.out.println("i am inside the main method");
		Overloading  t=new Overloading();
		t.main(10);
	}

	public static void main(int i)
	{
	System.out.println("i am inside the overloaded main method");
	}

}


//can we overlaod main method?