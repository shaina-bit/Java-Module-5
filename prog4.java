import java.io.*;

public class prog4 {
    public static void main(String[] args) {

        try {
            FileReader fr = new FileReader("input.txt");  // may throw FileNotFoundException
            BufferedReader br = new BufferedReader(fr);

            String line = br.readLine();   // may throw IOException
            System.out.println("First line: " + line);

            br.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");
        } catch (IOException e) {
            System.out.println("Error reading the file!");
        }
    }
}
