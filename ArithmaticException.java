public class ClassCasteException {
    public static void main(String[] args) {
        ArrayList<Integer> al=new ArrayList();
		al.add(10);
		al.add(12);
		
        System.out.println(al); // Throws ArrayIndexOutOfBoundsException
    }
}