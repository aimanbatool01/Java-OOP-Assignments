//Writing Data to a File (FileWriter)
import java.io.*;
public class WriteFile {
    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("data.txt");
        fw.write("Hello World");
        fw.close();
    }
}
