package WhileLoops;

import java.util.Scanner;
public class Qb_13 {
  public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.println("Enter the No : ");
	 int n = sc.nextInt();
	 
	 int odd = 1;
	 int sum = 0;
	 
	 while(odd <= n) {
		 if(odd % 2 != 0) 
	   sum = sum + odd ;
		 odd++;
	 }
	 System.out.println("sum of odd numbers between 1 and " + n + " are : " + sum );
}
}
