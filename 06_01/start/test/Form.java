import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Form {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/form");

        driver.findElement(By.id("first-name")).sendKeys("Alison Andrea");
        driver.findElement(By.id("last-name")).sendKeys("Guerra Gonzalez");
        driver.findElement(By.id("job-title")).sendKeys("QA Developer Intern");
        driver.findElement(By.id("radio-button-2")).click(); // College
        driver.findElement(By.id("checkbox-2")).click(); // Female
        driver.findElement(By.id("select-menu")).click();
        driver.findElement(By.cssSelector("option[value='1']")).click(); // We chose the option of using the tag and attribute
        driver.findElement(By.id("datepicker")).sendKeys("01/10/2004");
        driver.findElement(By.id("datepicker")).sendKeys(Keys.RETURN); // To close the datepicker
        driver.findElement(By.cssSelector(".btn.btn-lg.btn-primary")).click();
        driver.quit();
    }
}
