package locator_strategies;

import org.openqa.selenium.By;

import setup.Main;

public class Displayed extends Main {

  public static void main(String[] args) {

    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/web-form.html");

    boolean isVisible = driver.findElement(By.name("my-hidden")).isDisplayed();
    driver.quit();
  }
}
