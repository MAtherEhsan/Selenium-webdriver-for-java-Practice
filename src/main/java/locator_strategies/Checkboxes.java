package locator_strategies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.Main;

public class Checkboxes extends Main {

  public static void main(String[] args) {

    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/web-form.html");

    WebElement checkbox = driver.findElement(By.id("my-check-1"));
    boolean isSelected = checkbox.isSelected();

    if (!isSelected) {
      checkbox.click();
      System.out.println("Checkbox is now selected");
    }

    System.out.println("Checkbox is selected: " + isSelected);

    driver.quit();

  }

}
