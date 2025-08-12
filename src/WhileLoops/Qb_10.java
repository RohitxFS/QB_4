package WhileLoops;

import java.util.Scanner;

public class Qb_10 {
	 public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter The No : ");
		 int n = sc.nextInt();
		 
		 int a = 1;
		 System.out.println("Even numbers from 1 to " + n + " are : ");

		 
		 while(a <= n) {
			  if(a % 2 == 0)   
			  System.out.println(a);
			  a++;
		 }
	}
}
