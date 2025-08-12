package WhileLoops;

import java.util.Scanner;

public class Qb_11 {
	public static void main(String[] args) {
		
	System.out.println("Enter the no : ");
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	
	int a = 1 ;
	
	int sum = 0;
	
	while(a <= n) {
		sum = sum + a;
		a++;
	}
    System.out.println("Sum from 1 to " + n + " is: " + sum);

   }
 }
