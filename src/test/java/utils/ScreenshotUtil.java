package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import base.BaseTest;

public class ScreenshotUtil extends BaseTest {
		 public static String captureScreenshot(WebDriver driver, String testName) {

		        // Timestamp
		        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

		        // Folder Path
		        String folderPath = System.getProperty("user.dir") + "/screenshots/";

		        File folder = new File(folderPath);

		        // Create folder if not exists
		        if (!folder.exists()) {
		            folder.mkdir();
		        }

		        // Screenshot file name
		        String filePath = folderPath + testName + "_" + timeStamp + ".png";

		        try {
		            TakesScreenshot ts = (TakesScreenshot) driver;
		            File src = ts.getScreenshotAs(OutputType.FILE);
		            FileHandler.copy(src, new File(filePath));

		        } catch (IOException e) {
		            e.printStackTrace();
		        }

		        return filePath;
		    }
	}


