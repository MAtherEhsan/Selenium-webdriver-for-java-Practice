package locator_strategies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import setup.Main;

public class Challange_CompleteForm extends Main {

  public static void main(String[] args) {

    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/web-form.html");

    // Locate the "submit" button below another element
    driver.findElement(By.id("my-text-id")).sendKeys("Athar");

    driver.findElement(By.name("my-password")).sendKeys("password");
    ;

    driver.findElement(By.name("my-textarea")).sendKeys("I'm learning Selenium WebDriver");

    new Select(driver.findElement(By.name("my-select"))).selectByValue("3");

    WebElement checkedCheckbox = driver.findElement(By.id("my-check-1"));
    if (checkedCheckbox.isSelected()) {
      checkedCheckbox.click();
    }

    WebElement defaultCheckbox = driver.findElement(By.id("my-check-2"));
    if (!defaultCheckbox.isSelected()) {
      defaultCheckbox.click();
    }

    driver.findElement(By.id("my-radio-2")).click();

    driver.findElement(By.xpath("//button[text()='Submit']")).click();
    
    driver.quit();

  }

}
