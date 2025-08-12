package forloop;

import java.util.Scanner;

public class Qb_14 {
	
	 public static void main(String[] args) {
		 
		 Scanner sc = new Scanner(System.in);
		  
		 System.out.println("Enter The Number : ");
		 int n = sc.nextInt();
		 
		 int sum = 1;
		 
		 for(int a = 1 ; a<= n ; a++) {
			 
			sum = sum * a ;
		 }
		 System.out.println(" Factorial of " + n + " is : "+ sum);
			 
	}

}
