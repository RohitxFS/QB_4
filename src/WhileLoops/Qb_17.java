package WhileLoops;

import java.util.Scanner;

public class Qb_17 {
	 public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter the number : ");
		 int n = sc.nextInt();
		 
		 int reverse = 0;
		 
		 while(n != 0) {
			  int digit = n % 10 ;              // last digit nikalo 
			  reverse = reverse * 10 + digit ;   // create reverse number
			  n = n / 10;                        // last digit hatao
		 }
		 System.out.println(reverse);
	}

}
