package java_programming;



public class binary_search {
public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,7,8,9,10};
	int l=0;
	int h=a.length;
	int key=3;
for(int i=0;i<=a.length;i++) {
	int mid = (l+h)/2;

	if(key==a[i]) {
		System.out.println("found in middle");
		break;
	}
	if (a[mid]<key) {
		l=mid+1;
		System.out.println("found in rigth side");
		break;
		
	}
	if(a[mid]>key) {
		System.out.println("found in left side");
		break;
		
		
	}
	else {
		System.out.println("not found in array");
	}
	System.out.println("mid value "+mid);
}

}
}
