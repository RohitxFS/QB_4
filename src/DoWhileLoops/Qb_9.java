package DoWhileLoops;

import java.util.Scanner;

public class Qb_9 {
  public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the nummber");
	int n = sc.nextInt();
	
	int i = n;
	
	do {
		System.out.println(i);
		--i;
	}
	 while(i >= 1 );
}
}
