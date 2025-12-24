package java_programming;

public class binarysearch {
public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,7,8,9,10};
	int key=7;
	Boolean status = false;
	
	int l=0;
	int h=a.length-1;
	
	while(l<=h) {
		int mid =h+l/2;
		if(a[mid]==key) {
			System.out.println("is found");
			status=true;
			break;
			
		}
		if(a[mid]<key) {
			l=mid+1;
			System.out.println("is found");
			status=true;
			break;
			
		}
		if (a[mid]>key) {
			l=mid-1;
			System.out.println("is found");
			status=true;
			break;
		}
		else {
			System.out.println("not found");
		}
		
	}
}
}
