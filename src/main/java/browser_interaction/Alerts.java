package browser_interaction;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import setup.Main;

public class Alerts extends Main {

  public static void main(String[] args) {
    alerts();
    confirmations();
    prompts();
    waits();
    driver.quit();
  }

  public static void alerts() {
    driver.get("https://www.selenium.dev/selenium/web/alerts.html");
    driver.findElement(By.id("alert")).click();

    Alert alert = driver.switchTo().alert();
    String message = alert.getText();
    System.out.println("Alert message: " + message);
    alert.accept();
  }

  public static void confirmations() {
    driver.get("https://www.selenium.dev/selenium/web/alerts.html");
    driver.findElement(By.id("confirm")).click();

    Alert confirmation = driver.switchTo().alert();
    System.out.println("Confirmation message: " + confirmation.getText());
    confirmation.dismiss(); // you can accept() or dismiss()
  }

  public static void prompts() {
    driver.get("https://www.selenium.dev/selenium/web/alerts.html");
    driver.findElement(By.id("prompt")).click();

    Alert prompt = driver.switchTo().alert();
    prompt.sendKeys("Test input");
    System.out.println("Prompt message: " + prompt.getText());
    prompt.accept();
  }

  public static void waits() {
    driver.get("https://www.selenium.dev/selenium/web/alerts.html");
    driver.findElement(By.id("slow-alert")).click();

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    Alert slowAlert = wait.until(ExpectedConditions.alertIsPresent());
    System.out.println("Slow alert: " + slowAlert.getText());
    slowAlert.accept();
  }
}
