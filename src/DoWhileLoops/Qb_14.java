package DoWhileLoops;

import java.util.Scanner;

public class Qb_14 {
	 public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter The Number : ");
		int num =  sc.nextInt();
		
		int count = 0;
		
		  do {
			  count++;
			  num = num / 10;
		  }
		  while(num != 0);
		  System.out.println(count);
	}

}
