
package locator_strategies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import setup.Main;

public class Textboxes extends Main {

  public static void main(String[] args) {

    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/formPage.html");

    WebElement textbox = driver.findElement(By.name("id-name1"));
    textbox.getText();
    textbox.clear();
    textbox.sendKeys("Athar");

    driver.quit();
  

  }
}
