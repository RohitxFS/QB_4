package WhileLoops;

import java.util.Scanner;

public class Qb_8 {
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter The No : ");
	int n = sc.nextInt();
	 
    int i = 1;
    
	while(i <= n) {
		 int cube = i*i*i ;
		 System.out.println(cube);
		i++;
	}
  }
}
