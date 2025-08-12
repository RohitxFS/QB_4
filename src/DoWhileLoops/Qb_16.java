package DoWhileLoops;

import java.util.Scanner;

public class Qb_16 {
	 public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter The Number : ");
		 
		 int num = sc.nextInt();
		 
		 int fact = 1;
		 int i = 1;
		 
		 do {
			 fact = fact * i;
			 i++;
		 }
		 while(i <= num);
		 System.out.println(fact);
	}
}
