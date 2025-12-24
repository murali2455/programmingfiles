package java_programming;

public class linear_seach {
public static void main(String[] args) {
	int a[]= {1,2,3,4,5,6,7,8,9,10,11};
	int search_elelment=7;
	Boolean status = false;
	for(int i=0;i<=a.length;i++) {
		if(search_elelment==a[i]) {
			status=true;
			break;
		
		}else {
			status=false;
		}
	}

	if(status==true) {
		System.out.println("Element__Found");
	}else {
		System.out.println("Element_Not_Found");
	}





}
}
