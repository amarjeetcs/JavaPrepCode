public class Class {
    String name="Amarjeet";
    public void display() {
        System.out.println("This is parent Class.");
    }
}
class B extends Class{
    String name="amarjeet";
    void run()
	{
	System.out.println(super.name);
	System.out.println("This is child class.");
	}
}
class Test{
public static void main(String[] args) {
        B obj = new B(); // Instantiating the user-defined Class
        obj.run();
	obj.display();
	System.out.println(obj.name);
    }
}
