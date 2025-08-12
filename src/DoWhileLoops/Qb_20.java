package DoWhileLoops;

import java.util.Scanner;

public class Qb_20 {
  public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
	  
	  System.out.println("Enter The Number : ");
	  int num = sc.nextInt();
	  
	  int min = 9;
	  int digit;
	  
	   do {
		     digit = num % 10;
		    
		      if(min > digit) {
		    	  min = digit;
		      }
		      num = num / 10;
		      
	   }
	   while(num > 0);
	   System.out.println(min);
}
}
