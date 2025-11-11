
import java.io.*;
import java.io.FileReader;

public class SomethingWrong {
	public static void main(String[] args)throws Exception {
		try {
			something();
		}catch(Exception e)
		{
			System.out.println("this is handle");
		}
		
	}
	
	static void something() throws Exception{
		doSomething();
	}

	static void doSomething() throws Exception{
		doMoreSomething();
	}

	static void doMoreSomething() throws Exception{
		
			doMoreSomethingStuff();
		
	}

	static void doMoreSomethingStuff() throws Exception{
		
			FileReader fr = new FileReader("amarjeet.txt");
		
		
	}

}
