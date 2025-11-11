public class Singlelevel {
	int x=10;
	String str="usha hebbar";
	void run() {
		System.out.println("i am running with dad...");
	}
}

class Ram extends Singlelevel {
	void eat() {
		System.out.println("i am eating1...");
	}
        public static void main(String[] args) {
		Ram d = new Ram();
		d.run();
		d.eat();
		System.out.println(d.x);
		System.out.println(d.str);
		
		
	}
}

