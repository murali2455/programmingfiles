package java_programming;

import java.util.Iterator;

public class finbonacciSeries {
public static void main(String[] args) {
	int n1=0,n2=1,sum=0;

for (int i = 2; i <22; i++) {
	
	sum=n1+n2;
	System.out.println("sum->"+sum);
	n1=n2;
	n2=sum;
	

}
}
}