
@FunctionalInterface
interface Hello {
	void add(int a,int b);

}
class Run{
public static void main(String[] args) {
	Hello i=(int a,int b)->System.out.println(a+b);
		i.add(10,21);	
		}
		
	}
