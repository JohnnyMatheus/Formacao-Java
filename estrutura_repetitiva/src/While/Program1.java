package While;

import java.util.Scanner;

public class Program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		// Ler um valor enquanto for difente de 0
		int x = sc.nextInt();
		while (x != 0) {
			x = sc.nextInt();
		}
		sc.close();

	}

}
