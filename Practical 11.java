import java.io.*;

public class FileOperations {
    public static void main(String[] args) {
        try {
            File file = new File("sample.txt");

            if (file.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }

            FileWriter writer = new FileWriter(file);

            writer.write("Welcome to Java File Handling");
            writer.write("\nFile Input and Output Operations");

            writer.close();

            System.out.println("Data written successfully");

            FileReader reader = new FileReader(file);
            int ch;

            System.out.println("File Contents:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();

            FileWriter append = new FileWriter(file, true);
            append.write("\nNew Data Added");
            append.close();

            System.out.println("\nData appended successfully");

            if (file.exists()) {
                System.out.println("File Name: " + file.getName());
                System.out.println("File Size: " + file.length() + " bytes");
                System.out.println("File Path: " + file.getAbsolutePath());
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
