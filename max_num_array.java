package java_programming;

import java.util.Iterator;

public class max_num_array {
public static void main(String[] args) {
	int a[]= {50,40,20,10,80};
	int max=a[0];
	for(int i = 0 ; i<a.length;i++) {
		if(max<i) {
			max=a[i];
			
		}
	}
	System.out.println(max);
}
}
