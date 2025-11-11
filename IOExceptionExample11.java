import java.io.*;

public class IOExceptionExample11 {
    public static void main(String[] args){
            try{
            BufferedReader reader = new BufferedReader(new FileReader("nonexistentfile.txt"));
            }
        catch(Exception e)
	{
	System.out.println("exception handled");
	}
    }
}