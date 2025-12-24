package java_programming;

public class eachwordrevers {
public static void main(String[] args) {
	String str="welcome to qspiders";
	String word[]=str.split(" ");//splitting string after ever space
	String rev_string=" ";
	for(String w:word ){
		String rev_word = " ";
		for(int i=w.length()-1;i>=0;i-- ){
			
			rev_word=rev_word+w.charAt(i);
			
		}
		rev_string=rev_string+rev_word;
	}
	System.out.println(rev_string.trim());
}
}
