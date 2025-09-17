package locator_strategies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.Main;

public class Challange_DetextVisibility extends Main {

  public static void main(String[] args) {

    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/coordinates_tests/page_with_hidden_element.html");

    WebElement box = driver.findElement(By.id("box"));

    if (box.isDisplayed()) {
      box.click();
    } else {
      System.out.println("box is not visible");
    }

    driver.quit();
  }

}
