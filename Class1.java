public class Class1 {
    String name="amarjeetC1";
    void display() {
        System.out.println("This is parent Class1.");
    }
}
class B extends Class1{
    String name="amarjeetB";
    void display()
	{
	super.display();
	System.out.println(super.name);
	System.out.println("This is child class B.");
	}
}
class C extends B
{
String name="amarjeetC";
 void display()
	{
	super.display();
	System.out.println(super.name);
	System.out.println("This is Class C method");
	}
}

class D extends C
{
String name="amarjeetD";
 void display()
	{
	super.display();
	System.out.println(super.name);
	System.out.println("This is Class D method");
	}
}

class Test{
public static void main(String[] args) {
        D obj = new D(); // Instantiating the user-defined Class
	obj.display();
    }
}
