package DoWhileLoops;

public class Qb_10 {
	 public static void main(String[] args) {
		
		int num = 5;
		int i= 1;
		
		do {
			
			int digit = i * num; 
			
			System.out.println(num + " x " + i + " = " + digit);
			i++;
		}
		while(i <= 10);
	}

}
