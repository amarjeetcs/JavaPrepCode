public class A2 {
   void eating()
   {
	   System.out.println("i am eating in class A2");
   }
}

class B1 extends A2{
	void runing()
	{
		System.out.println("i am running in class B1");
	}
}

class C extends A2{
	void sleeping()
	{
		System.out.println("i am sleeping class C");
	}
}

class D extends A2{
	void doing()
	{
		System.out.println("i am doing someting in class D");
	}
}

class E extends A2{
	void laughing()
	{
		System.out.println("i am laughfing in class E");
	}
	
	public static void main(String[] args) {
		E e= new E();
		e.laughing();
		e.eating();
	
		
		D d=new D();
		d.doing();
		d.eating();
	}
}