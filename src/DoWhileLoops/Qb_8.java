package DoWhileLoops;

import java.util.Scanner;
public class Qb_8 {
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the number : ");
	int n = sc.nextInt();
	
	int i=1;
	
	  do {
		  
		   if(i % 5 != 0 )
			   System.out.println(i);
		  i++;
	  }
	  while(i <= n);
	   
}
}
