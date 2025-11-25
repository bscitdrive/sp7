/*
Write a selenium script to take screenshot of 
http://demo.guru99.com/test/newtours/index.php
*/

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Question_1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		
		System.setProperty("webdriver.gecko.driver", "E:\\Sem_3\\STQA\\Selenium_setup\\geckodriver.exe");
        WebDriver driver = new FirefoxDriver();
        
        // Open the desired webpage
        driver.get("http://demo.guru99.com/test/newtours/index.php");
        
        // Setting Screenshot capability in browser
        TakesScreenshot ss = ((TakesScreenshot) driver);
        
        // Take a screenshot in file format and save it in ssFile
        File ssFile = ss.getScreenshotAs(OutputType.FILE);
        
        // ssFile is stored in temporary folder of browser
        System.out.println("Location of ssFile: " + ssFile.getAbsolutePath());
        
        // Create new file test.png and store ssFile
        File DestinationFile = new File("E:\\Sem_3\\STQA\\Output\\test.png");
        
        // Copy ssFile to DestinationFile
        Files.copy(ssFile.toPath(), DestinationFile.toPath());
    
        System.out.println("Screenshot copied at E:\\Sem_3\\STQA\\Output\\test.png");
        
        Thread.sleep(1000);
        driver.quit();

	}

}

