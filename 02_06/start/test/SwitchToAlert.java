import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToAlert {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/switch-window");

        WebElement alertButtons = driver.findElement(By.id("alert-button"));
        alertButtons.click();

        // Now we need to use the Alert class to define a new alert object
        // and then to be able to switch to that alert
        Alert alert = driver.switchTo().alert();
        // Then we use the .accept() in order to press OK and then close that alert
        alert.accept();

        driver.quit();
    }
}
