package java_programming;

public class prime_num {

	public static void main(String[] args) {
		int num = 4;
		int count = 0;

		if (num > 1) {
			for (int i = 1; i < num; i++) {
				if (num % i == 0) {
					
					count++;
				} 
			}
		} else {
			System.out.println("not a prime num" + count);
		}

		if (count == 2) {
			System.out.println("prime num"+" "+count);
		} else {
			 System.out.println("not a prime num"+" "+count);
		}
	}
}
