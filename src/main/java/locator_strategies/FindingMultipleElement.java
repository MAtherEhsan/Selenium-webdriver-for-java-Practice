package locator_strategies;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.Main;

public class FindingMultipleElement extends Main {

  public static void main(String[] args) {

    // Navigate to a valid page (update URL if needed)
    driver.get("https://www.selenium.dev/selenium/web/formPage.html");

    List<WebElement> radioButtons = driver.findElements(By.cssSelector("input[type='radio'"));
    System.out.println(radioButtons.size());
    driver.quit();
  }
}
