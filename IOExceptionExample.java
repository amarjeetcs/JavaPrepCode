import java.io.FileReader;
import java.io.FileNotFoundException;
class IOExceptionExample {
    public static void main(String[] args) throws Exception{
        
            FileReader reader = new FileReader("non_existent_file.txt");
 
       
    }
}
