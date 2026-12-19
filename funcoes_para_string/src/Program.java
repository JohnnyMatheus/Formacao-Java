
public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String original = "abcde FGHIJ abc DEFG";

		String s01 = original.toLowerCase();
		String s02 = original.toUpperCase();
		String s03 = original.trim();
		String s04 = original.substring(2);
		String s05 = original.substring(2, 9);
		String s06 = original.replace("a", "x");
		String s07 = original.replace("abc", "xyz");
		int i = original.indexOf("bc");
		int j = original.lastIndexOf("bc");
		

		System.out.println("Original: " + original);
		System.out.println("toLowerCase: " + s01);
		System.out.println("toUpperCase: " + s02);
		System.out.println("trim: " + s03);
		System.out.println("substring(2): " + s04);
		System.out.println("substring(2,9): " + s05);
		System.out.println("replace: " + s06);
		System.out.println("replace: " + s07);
		System.out.println("indexOf: "+ i);
		System.out.println("lastIndexOf: " +j);
		
		System.out.println("###################################");
		
		String s = "Johnny ciencia computacao";
		
		String[] vect = s.split(" ");
		System.out.println(vect[0]);
		System.out.println(vect[1]);
		System.out.println(vect[2]);
		
		String palavra1 = vect[0];
		String palavra2 = vect[1];
		String palavra3 = vect[2];
		
		
		
		
		
		
		
		
		
		

	}

}
