package DoWhileLoops;

import java.util.Scanner;

public class Qb_15 {
	 public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" Enter The Number : ");
		int num = sc.nextInt();
		
		int sum = 0;
		
		 do { 
			 int digit = num % 10;   // last digit nikala  
			 sum = sum + digit;       // digit ko joda sum me
			 num = num / 10;           // last digit hatao
			 
		 }
		   while (num != 0);
		   System.out.println(sum);
	}

}
