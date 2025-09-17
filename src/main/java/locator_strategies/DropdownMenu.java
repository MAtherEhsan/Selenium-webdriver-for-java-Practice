package locator_strategies;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import setup.Main;

public class DropdownMenu extends Main {

  public static void main(String[] args) {

    // Navigate to the dropdown menu page
    driver.get("https://www.selenium.dev/selenium/web/web-form.html");

    // Locate the dropdown menu element
    Select dropdown = new Select(driver.findElement(By.name("my-select")));
    dropdown.selectByVisibleText("Three");
    dropdown.selectByValue("2");
    dropdown.selectByIndex(1);

    WebElement selectedOption = dropdown.getFirstSelectedOption();
    List<WebElement> selectedOptions = dropdown.getAllSelectedOptions();

    System.out.println("Selected Options:");
    for (WebElement option : selectedOptions) {
      System.out.println(" - " + option.getText());

      dropdown.deselectByValue("2");
      dropdown.deselectByIndex(1);
      dropdown.deselectByVisibleText("Three");
    }

    // Close the browser
    driver.quit();
  }

}
