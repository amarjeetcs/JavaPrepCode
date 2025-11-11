import java.io.*;
import java.util.Scanner;
public class FileNotFoundExample {

    public static void main(String[] args) {
        try{
	File file = new File("nonexistent.txt");
        Scanner sc = new Scanner(file);
	}
	catch(Exception e)
	{
	System.out.println("Exceptin Handled");
	System.exit(0);
	}
	finally{
	System.out.println("always execute");
	}
    }
}
