public class Class12 {
    String name="amarjeetC1";
    void display1() {
        System.out.println("This is parent Class1.");
    }
}
class B extends Class12{
    String name="amarjeetB";
    void display2()
	{
	System.out.println("This is child class B.");
	}
}
class C extends Class12
{
String name="amarjeetC";
 void display3()
	{
	System.out.println(super.name);
	System.out.println("This is Class C method");
	}
}

class D extends Class12
{
String name="amarjeetD";
 void display4()
	{
	System.out.println(super.name);
	System.out.println("This is Class D method");
	}
}

class Test{
public static void main(String[] args) {
	
        D obj = new D(); // Instantiating the user-defined Class
	obj.display1();
    }
}
