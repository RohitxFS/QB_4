package WhileLoops;

import java.util.Scanner;

public class Qb_20 {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter the no");
		 int n = sc.nextInt();
		 
		 int maxdigit = 1;
		 
		 while(n != 0) {
			 int digit = n % 10 ; 
			  if(maxdigit < digit) {
				  maxdigit = digit;
			  }
			  n = n / 10;
		 }
		 System.out.println(maxdigit);
	}

}
