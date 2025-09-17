package browser_interaction;

import org.openqa.selenium.By;

import setup.Main;

public class IFrams extends Main {

  public static void main(String[] args) {
    driver.get("https://www.selenium.dev/selenium/web/click_tests/click_in_iframe.html");

    // Switch to the iframe
    driver.switchTo().frame("ifr");
    driver.findElement(By.id("link")).click();

    // Switch back to the main content
    driver.switchTo().defaultContent();

    System.out.println("Switched back to main content");

    driver.quit();
  }

}
