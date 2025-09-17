import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager; // ✅ import this

public class BaseTests {

  protected static WebDriver driver;

  @BeforeAll
  public static void setUp() {
    WebDriverManager.chromedriver().setup(); // ✅ correct way
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--no-sandbox"); // ⚠ this is not headless, just disables sandbox
    driver = new ChromeDriver(options);
  }

  // @AfterAll
  // public static void tearDown() {
  //   driver.quit();
  // }
}
