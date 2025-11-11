import java.io.FileReader;
import java.io.FileNotFoundException;
public class ThrowsKey {
    
    public static void main(String[] args) {
        try {
            // Call the method that throws the exception
            readFile("non_existent_file.txt");
        } catch (FileNotFoundException e) {
            // Handle the exception thrown by readFile method
            System.out.println("File not found: " + e.getMessage());
        } catch (Exception e) {
            // Catch any other exceptions that may occur
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
    
    // Method that throws FileNotFoundException
    public static void readFile(String fileName) throws FileNotFoundException {
        // Attempt to open the specified file
        FileReader reader = new FileReader(fileName);
        // Additional file processing can be done here
    }
}
