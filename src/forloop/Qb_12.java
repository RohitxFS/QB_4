package forloop;

import java.util.Scanner;

public class Qb_12 {
	 public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter No : ");
		int n = sc.nextInt();
		
		int sum = 0;
		
		for(int i = 1 ; i <= n ; i++) {
			 
			if(i % 2 == 0) {
				sum += i;
		   }
	  }
		 System.out.println("sum of all even no from 1 to " + n +" are " + sum);
	}

}
