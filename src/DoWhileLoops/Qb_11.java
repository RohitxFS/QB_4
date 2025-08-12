package DoWhileLoops;

import java.util.Scanner;

public class Qb_11 {
   public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
	  
	  System.out.println("Enter the number : ");
	  int n = sc.nextInt();
	  
	  int i = 1 ;
	  int sum = 0;
	  
	    do {
	    	sum = sum + i;
	 
	    	i++;
	    }
	    while(i <= n );
	   	System.out.println(sum);
}
}
