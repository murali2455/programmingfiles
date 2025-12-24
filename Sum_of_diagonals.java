package java_programming;

public class Sum_of_diagonals {
public static void main(String[] args) {
	int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
	int	sum=0;
	for(int i=0;i<a.length;i++) {
	
		if(i==i) {
			sum=sum+a[i][i];
		}
	}
	System.out.print(sum);
	
	
}
}
