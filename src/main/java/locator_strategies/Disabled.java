package locator_strategies;

import org.openqa.selenium.By;

import setup.Main;

public class Disabled extends Main {

  public static void main(String[] args) {

    // Navigate to the form page
    driver.get("https://www.selenium.dev/selenium/web/web-form.html");

    // Check if the disabled element is not enabled
    boolean isEnabled = driver.findElement(By.name("my-disabled")).isEnabled();
    
    // Print the result
    System.out.println("Is the disabled element enabled? " + isEnabled);
    
    driver.quit();
  }
  
}
