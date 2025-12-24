package java_programming;

public class fillter_vowels {
public static void main(String[] args) {
	String str="manualtestInG";
	int count=0;
	String copy="";
	String  consonants = null;
	
    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);

        // Check if it's an alphabet and NOT a vowel
        if (Character.isLetter(ch) && !(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')) {
            consonants += ch;
            count++;
        }
    }
	
    System.out.println("Consonants: " + consonants);
    System.out.println("Total Consonants: " + count);
}
}

