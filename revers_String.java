package java_programming;

import java.util.Iterator;

public class revers_String {
public static void main(String[] args) {
	String name="saimurali";
	String rev="";
for(int i=name.length()-1;i>=0;i--) {
	rev=rev+name.charAt(i);
	
	
}
System.out.println(rev);
}
}
