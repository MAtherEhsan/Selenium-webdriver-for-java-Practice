package wait_strategies;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import setup.Main;

public class ExplicitWaits extends Main {

  public static void main(String[] args) {
    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/dynamic.html");

    // Use explicit wait to ensure the element is visible before interacting with it
    WebElement textbox = driver.findElement(By.id("revealed"));
    driver.findElement(By.id("reveal")).click();

    var wait = new WebDriverWait(driver, Duration.ofSeconds(2));
    wait.until(ExpectedConditions.visibilityOf(textbox));

    // Clean up
    driver.quit();
  }

}
