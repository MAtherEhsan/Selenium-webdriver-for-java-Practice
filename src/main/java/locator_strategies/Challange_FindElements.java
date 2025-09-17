package locator_strategies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


import setup.Main;

public class Challange_FindElements extends Main{

  public static void main(String[] args) {

    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/formPage.html");

    // Locate the "submit" button below another element
    WebElement imageButton = driver.findElement(By.id("imageButton"));
    WebElement clickButton = driver.findElement(By.cssSelector("input[value='Click!']"));
    WebElement nameTextBox = driver.findElement(By.name("id-name1"));

    System.out.println("Image Button text: " + imageButton.getAttribute("id"));
    System.out.println("Button text: " + clickButton.getAttribute("value"));
    System.out.println("Text box value: " + nameTextBox.getAttribute("value"));

    driver.quit();
  }
}
