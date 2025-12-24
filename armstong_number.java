package java_programming;

public class armstong_number {
public static void main(String[] args) {
	int num=153;
	int org_num=num;
	int sum=0;
	int r=0;
	while(num>0) {
		r=num%10;
		num=num/10;
		sum=r*r*r+sum;
	}
	System.out.println(sum);

	if(org_num==sum) {
		System.out.println("is equle"+sum);
	}
	else {
		System.out.println("is not equle");
	}
	
}

}
