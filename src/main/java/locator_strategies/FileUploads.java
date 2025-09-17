package locator_strategies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.Main;

public class FileUploads extends Main{

  public static void main(String[] args) {

    // Navigate to the file upload page
    driver.get("https://www.selenium.dev/selenium/web/web-form.html");

    String filePath = "D:\\Learning\\Testing\\Projects\\Test Automation Selenium-webdriver for java\\src\\main\\resources\\file.txt";
    WebElement uploadElement = driver.findElement(By.name("my-file"));
    
    uploadElement.sendKeys(filePath);

    // Close the browser
    driver.quit();
  }

}
