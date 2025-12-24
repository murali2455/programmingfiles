package java_programming;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.Buffer;

public class wite_to_textfile {
public static void main(String[] args) throws IOException {
	FileWriter file  = new FileWriter("C:\\Users\\Sai Murali\\OneDrive\\Documents\\text143.txt");
	BufferedWriter bw = new BufferedWriter(file);
	bw.write("hello world");
}
}
