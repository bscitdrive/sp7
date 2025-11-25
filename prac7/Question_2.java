/*
Write a selenium script to demonstrate explicit and implicit waits on 
https://demoqa.com/alerts
*/
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Question_2 {

	public static void main(String[] args) throws InterruptedException {
		

		System.setProperty("webdriver.gecko.driver", "E:\\Sem_3\\STQA\\Selenium_setup\\geckodriver.exe");
        WebDriver driver = new FirefoxDriver();

        // Open the website
        driver.get("https://demoqa.com/alerts");

        // Set implicit wait (applies globally for element searches)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // Click the button that triggers an alert after 5 seconds
        driver.findElement(By.id("timerAlertButton")).click();
        Thread.sleep(2000);
        // Create explicit wait to wait for the alert to appear
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());
        Thread.sleep(2000);
        // Switch to alert and accept it
        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        Thread.sleep(2000);
        alert.accept();

        System.out.println("Alert handled successfully!");

        Thread.sleep(1000);
        driver.quit();
	}

}

