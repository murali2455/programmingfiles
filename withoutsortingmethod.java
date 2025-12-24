package java_programming;

import java.util.Arrays;

public class withoutsortingmethod {
public static void main(String[] args) {
	int arr[]= {5,4,3,2,1,0};
	System.out.println("orginal array"+Arrays.toString(arr));
	int temp=0;
	for(int i=0;i<arr.length;i++) {
		for(int j=i+1;j<arr.length;j++)
		{
			if(arr[j]<arr[i]) {
				temp=arr[i];//big number storing temp
						arr[i]=arr[j];//small number is storing in big number empty space
							arr[j]=temp;// storing number inplace of small number  
			}
		}		
	}
	System.out.println("After sorting: " + Arrays.toString(arr));
}
}
