package utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ReportUtil {

    private static StringBuilder log = new StringBuilder();

    public static void log(String message) {
        log.append(message).append("\n");
    }

    public static void saveReport() {
        try {
            File folder = new File("reports");
            if (!folder.exists()) {
				folder.mkdirs();
			}

            FileWriter writer = new FileWriter("reports/report.txt");
            writer.write(log.toString());
            writer.close();

            System.out.println("Report generated at: reports/report.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
