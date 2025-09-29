import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollToElement {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/scroll");

        WebElement full_name = driver.findElement(By.id("name"));

        Actions actions = new Actions(driver);
        actions.moveToElement(full_name);
        full_name.sendKeys("Alison Andrea Guerra Gonzalez");

        WebElement date = driver.findElement(By.id("date"));
        date.sendKeys("09/17/2025");

        driver.quit();
    }
}
