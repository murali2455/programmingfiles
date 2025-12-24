package java_programming;

public class min_num_in_array {
public static void main(String[] args) {
	int a[]= {9,8,7,6,5,4,3,2,1};
	int min = a[0];
for(int i=0;i<a.length;i++) {
	if(min>a[i]) {
	
		min=a[i];
	}
}
System.out.println(min);
}
}
