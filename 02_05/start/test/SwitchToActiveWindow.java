import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToActiveWindow {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/switch-window");

        WebElement newTabButton = driver.findElement(By.id("new-tab-button"));
        newTabButton.click();

        // We want to get both of the window handles and then switch to the handle for the tab that is open

        //Before that, we need to know the handle or the ID of the window to switch to
        // The driver is still focusing on the original window open, so this gives me the first tab
        String originalHandle = driver.getWindowHandle();

        // Then for the next step, we want to do a for loop to iterate through the two handles
        // and be able to switch back to the tab that was originally opened

        // getWindowHandles() will get two window handles based on both tabs that are open
        for(String handle1 : driver.getWindowHandles()) {
            // This will focus on switching to the second tab that's open
            driver.switchTo().window(handle1);
        }

        // Then we switch back to the original window, the first tab
        driver.switchTo().window(originalHandle);

        driver.quit();
    }
}
