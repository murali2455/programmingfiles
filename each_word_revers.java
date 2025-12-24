package java_programming;

public class each_word_revers {
public static void main(String[] args) {
	 String str = "welcome to india";
     String words[] = str.split(" ");
     String str_rev = "";

     for (String w : words) {
         String str_word = "";
         for (int i = w.length() - 1; i >= 0; i--) {
             str_word=str_word + w.charAt(i);
         }
         str_rev += str_word + " ";
     }

     System.out.println(str_rev);
 }
}


