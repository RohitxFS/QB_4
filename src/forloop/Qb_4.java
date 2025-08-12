package forloop;

import java.util.Scanner;

public class Qb_4 {
	 public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the table no : ");
		int i = sc.nextInt();
		
		System.out.println("Reverse table of " + i + " is : ");
		
		for(int a = 10 ; a>=1 ; a--) {
			System.out.println(a*i);
		}
	}

}
