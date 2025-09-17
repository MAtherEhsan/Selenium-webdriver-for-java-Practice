package locator_strategies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.Main;

public class FindingAnElement extends Main{

  public static void main(String[] args) {

    driver.get("https://www.selenium.dev/selenium/web/formPage.html");

    // Locate email textbox and type text
    WebElement emailTextbox = driver.findElement(By.id("email"));
    emailTextbox.sendKeys("user123@gmail.com");

    // Close the browser
    driver.quit();
  }
}
