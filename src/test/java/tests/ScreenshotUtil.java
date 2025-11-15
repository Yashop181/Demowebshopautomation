package tests;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String testName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String folder = "screenshots/";
            Files.createDirectories(Paths.get(folder)); // create folder if missing

            String path = folder + testName + "_" + System.currentTimeMillis() + ".png";

            Files.copy(src.toPath(), Paths.get(path));

            System.out.println("Screenshot saved at: " + path);

        } catch (Exception e) {
            System.out.println("Screenshot Capture Failed: " + e.getMessage());
        }
    }
}
