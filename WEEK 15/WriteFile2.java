//Writing to a File using BufferedWriter
import java.io.*;
public class WriteFile2 {
    public static void main(String[] args) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("data.txt"));
        bw.write("Hello World");
        bw.newLine();
        bw.write("Java File Handling");
        bw.close();
    }
}
