import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Autocomplete {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/autocomplete");

        WebElement autocomplete = driver.findElement(By.id("autocomplete"));
        autocomplete.sendKeys("23 Cornelia St, New York, NY");

        WebDriverWait wait = new WebDriverWait(driver, 10);


        WebElement dismissButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("dismissButton")));
        dismissButton.click();

        WebElement street_number = driver.findElement(By.id("street_number"));
        street_number.sendKeys("23");
        WebElement route = driver.findElement(By.id("route"));
        route.sendKeys("Cornelia St");
        WebElement city = driver.findElement(By.id("locality"));
        city.sendKeys("New York");
        WebElement state = driver.findElement(By.id("administrative_area_level_1"));
        state.sendKeys("New York");
        WebElement zip = driver.findElement(By.id("postal_code"));
        zip.sendKeys("10014");
        WebElement country = driver.findElement(By.id("country"));
        country.sendKeys("USA");

        driver.quit();
    }
}
