package actions;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import setup.Main;

public class Challange_MultipleKeyPresses extends Main {
  public static void main(String[] args) {
    driver.get("https://www.selenium.dev/selenium/web/keyboard_shortcut.html");

    new Actions(driver)
        .keyDown(Keys.CONTROL)
        .keyDown(Keys.SHIFT)
        .sendKeys("1")
        .keyUp(Keys.CONTROL)
        .keyUp(Keys.SHIFT)
        .perform();

    driver.quit();

  }

}
