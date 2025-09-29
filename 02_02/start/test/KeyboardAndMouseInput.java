import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class KeyboardAndMouseInput {
    public static void main(String[] args) {

        // It sets the location to the ChromeDriver
        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        // Create new instance of ChromeDriver
        WebDriver driver = new ChromeDriver();

        // And now use this to visit the web Formy
        driver.get("https://formy-project.herokuapp.com/keypress");

        // Find the text input element by its id
        WebElement name = driver.findElement(By.id("name"));

        // Click and enter something to the textbox
        name.click();
        name.sendKeys("Alison Guerra");

        // Find the button element by its id and click
        WebElement button = driver.findElement(By.id("button"));
        button.click();

        driver.quit();
    }
}