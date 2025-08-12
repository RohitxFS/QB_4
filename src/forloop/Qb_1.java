package forloop;

import java.util.Scanner;

public class Qb_1 {
	 public static void main(String[] args) {
//		 Scanner sc = new Scanner(System.in);
//		 
//		 System.out.println("Enter a number");
//		 int n = sc.nextInt();
//		 
//		 System.out.println("natural no from 1 to "+ n + "are");
//		 
//		 for(int i = 1; i <= n ; ++i) {
//			 System.out.println(i);
//		 }
//		 
//		 
		 String s = "java";
		 System.out.println(System.identityHashCode(s));
		 
		 s = s.toLowerCase();
		 System.out.println(System.identityHashCode(s));
		 System.out.println(s);
		 
		 
		 
		 String s1 = new String("java");
		 s = s.toUpperCase();
		 System.out.println(s1);
	}

}
