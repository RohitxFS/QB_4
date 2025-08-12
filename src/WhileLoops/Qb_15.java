package WhileLoops;

import java.util.Scanner;

public class Qb_15 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the no : ");
		int n = sc.nextInt();
	
		int sum = 0;
		
		while(n != 0) { 
			int digit = n % 10;      // Last digit nikalo
			sum = sum + digit;       // Digit ko sum mein jodo
			n = n / 10;              // Last digit hatao
		}
		System.out.println(sum);
	}
}
