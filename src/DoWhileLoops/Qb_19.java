package DoWhileLoops;

import java.util.Scanner;

public class Qb_19 {
  public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.println("Enter the number : ");
	 int num = sc.nextInt();
	 
	 int max = 1;
	 int digit ;
	 
	  do {
		   digit = num % 10;
		  
		  if(max < digit) {
			   max = digit;  
		  }
		  num = num / 10;
	  }
		  while(num > 0);
		     System.out.println(max);
	  

}
}
