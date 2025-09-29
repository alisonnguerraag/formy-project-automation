import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class ExecuteJavascript {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/modal");

        WebElement modalButton = driver.findElement(By.id("modal-button"));
        modalButton.click();

        WebElement closeButton = driver.findElement(By.id("close-button"));
        // We create an object js using the JavascriptExecutor class
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // Then I can use this JavaScript object, js, to execute a script,
        // to be able to click the CloseButton since it is hard to click
        js.executeScript("arguments[0].click();", closeButton);

        driver.quit();
    }
}
