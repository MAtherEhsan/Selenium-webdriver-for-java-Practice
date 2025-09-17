package wait_strategies;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.FluentWait;

import setup.Main;

public class FluentWaits extends Main {

  public static void main(String[] args) {
    driver.get("https://www.selenium.dev/selenium/web/dynamic.html");

    // Click to add boxes
    driver.findElement(By.id("adder")).click();

    // FluentWait for dynamic element
    FluentWait wait = new FluentWait<>(driver)
        .withTimeout(Duration.ofSeconds(5))
        .pollingEvery(Duration.ofMillis(200))
        .ignoring(NoSuchElementException.class);

    WebElement box = (WebElement) wait.until(d -> {
      var elements = driver.findElements(By.cssSelector("div[id^='box0']"));
      return elements.isEmpty() ? null : elements.get(0);
    });

    System.out.println("Box found: " + box.getText());

    driver.quit();
  }
}
