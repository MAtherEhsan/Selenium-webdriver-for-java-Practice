package locator_strategies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

import setup.Main;

public class RelativeLocatorExample extends Main {

  public static void main(String[] args) {
    
    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/formPage.html");

    // Locate the "submit" button below another element
    WebElement bottomButton = driver.findElement(
        RelativeLocator.with(By.name("submit")).below(By.id("submit")));

    System.out.println("Button text: " + bottomButton.getAttribute("value"));

    driver.quit();
  }
}
