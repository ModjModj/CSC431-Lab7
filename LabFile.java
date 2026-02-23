import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LabFile {
    public static void main(String[] args) {
        try {
            String fileName = "SSAK.txt";
            FileWriter writer = new FileWriter(fileName);
            
            writer.write("Names:\n");
            writer.write("Elijah Simmonds\n");
            writer.write("Micah Suk\n");
            writer.write("Colin Kerker\n");
            writer.write("William Anklam\n\n");
            
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            writer.write("Current Time: " + now.format(formatter));
            
            writer.close();
            System.out.println("File created: " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}