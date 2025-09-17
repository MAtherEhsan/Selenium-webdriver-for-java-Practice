package wait_strategies;

import java.time.Duration;

import org.openqa.selenium.By;

import setup.Main;

public class ImplicitWaits extends Main {

  public static void main(String[] args) {

    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/dynamic.html");

    driver.findElement(By.id("reveal")).click();
    driver.findElement(By.id("revealed")).sendKeys("I SEE YOU");

    // Clean up
    driver.quit();
  }

}
