package DoWhileLoops;

import java.util.Scanner;

public class Qb_17 {
	 
	 public static void main(String[] args) {
 
     System.out.println("Enter The Number : ");
	 Scanner sc = new Scanner(System.in);
	 int num = sc.nextInt();
	 
	 int reverse = 0 ;
	   
	  do {
		  int digit = num % 10;  
		  reverse = reverse * 10 + digit ;
				  num = num / 10;
	  } 
	  while (num != 0);
	   System.out.println(reverse);
	   
}
}
