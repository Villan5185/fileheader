package testingclss;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class AssignmentFileHandler {

    public static void main(String[] args) {

        String fileName = "assignment.txt";
        File file = new File(fileName);

       
        try {
            if (file.createNewFile()) {
                System.out.println("File created successfully: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }

            FileWriter writer = new FileWriter(file);
            writer.write("Java File Handling Practice");
            writer.close();
            System.out.println("Content written successfully.");

        } catch (IOException e) {
            System.out.println("Error while creating or writing to file.");
            e.printStackTrace();
        }

        
        try {
            FileReader reader = new FileReader(file);
            BufferedReader br = new BufferedReader(reader);

            String line;
            System.out.println("Reading file content:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            reader.close();
            System.out.println("File read successfully.");

        } catch (IOException e) {
            System.out.println("Error while reading the file.");
            e.printStackTrace();
        }

       
        if (file.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("Failed to delete the file.");
        }
    }
}