package java_programming;

import java.util.Iterator;

public class sumofdigits {
public static void main(String[] args) {
	int num = 123;
	int sum=0;
	for(int i=0;i<num;i++) {
		sum=sum+num%10;
		num=num/10;
	}
	System.out.println(sum);
}
}
