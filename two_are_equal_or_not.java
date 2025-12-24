package java_programming;

import java.lang.reflect.Array;
public class two_are_equal_or_not {
	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		int b[]= {1,2,3,4,9};
		boolean status = false;
		if(a.length==b.length) {
			for (int i = 0; i < b.length; i++) {
				if(a[i]!=b[i]) {
					status=true;
				}
			}
		}
		if(status==true) {
			System.out.println("both are equle");
		}else {
			System.out.println("not equle");
		}
	}
}
