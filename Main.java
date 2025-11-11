import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) {
        
            Main m = new Main();
            
            Method showMethod = Main.class.getMethod("show");
            
            
            
        
    }

    void show() {
        System.out.println("This is the show method");
    }
}
