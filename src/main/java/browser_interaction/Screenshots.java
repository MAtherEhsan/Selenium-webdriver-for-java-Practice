package browser_interaction;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Base64;
import java.nio.file.Files;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.browsingcontext.BrowsingContext;
import org.openqa.selenium.remote.RemoteWebElement;

import setup.Main;

public class Screenshots extends Main {

  public static void main(String[] args) {

    driver.get("https://www.selenium.dev/selenium/web/web-form.html");
    var browsingContext = new BrowsingContext(driver, driver.getWindowHandle());

    // Full page
    String fullScreenshot = browsingContext.captureScreenshot();
    saveScreenshot(fullScreenshot, "full_Screenshot.png");

    // Element
    WebElement colorPicker = driver.findElement(By.name("my-colors"));
    String internalElementId = ((RemoteWebElement) colorPicker).getId();
    String elementScreenshot = browsingContext.captureElementScreenshot(internalElementId);
    saveScreenshot(elementScreenshot, "element_Screenshot.png");

    // ViewPort
    driver.findElement(By.name("my-date")).click();
    var datePicker = driver.findElement(By.className("datepicker")).getRect();
    String viewportScreenshot = browsingContext.captureBoxScreenshot(
        datePicker.getX(),
        datePicker.getY(),
        datePicker.getWidth() + 50,
        datePicker.getHeight());
    saveScreenshot(viewportScreenshot, "viewport_screenshot.png");

    driver.quit();
  }

  private static void saveScreenshot(String screenshot, String filename) {
    var decodeScreenshot = Base64.getDecoder().decode(screenshot);
    try {
      String path = "D:\\Learning\\Testing\\Projects\\Test Automation Selenium-webdriver for java\\src\\main\\saveScreenshot\\";
      Files.write(Paths.get(path + filename), decodeScreenshot);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
