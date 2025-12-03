import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LogService {
    private List<String> logs = new ArrayList<>();

    public void log(String message) {
        logs.add(message);
    }

    public void exportLogs(String fileName) {
        try (FileWriter fw = new FileWriter(fileName)) {
            for (String s : logs)
                fw.write(s + "\n");
        } catch (IOException ex) {
            System.out.println("Log export error");
        }
    }
}