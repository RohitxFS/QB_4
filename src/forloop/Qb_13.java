package forloop;

import java.util.Scanner;

public class Qb_13 {
  public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
	  
	  System.out.println("Enter no : ");
	  int n = sc.nextInt();
	  
	  int sum = 0;
	  
	  for(int i = 0 ; i <= n  ; i++) {
		  if(i % 2 != 0) {
			  sum += i ;
		  }
	  }
	  System.out.println("sum of all odd no from 1 to " + n +" are " + sum);
	
  }
  
}
