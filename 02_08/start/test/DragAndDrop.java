import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/dragdrop");

        WebElement image = driver.findElement(By.id("image"));

        WebElement box = driver.findElement(By.id("box"));

        // now we want to find a new instance of the Actions class:
        Actions actions = new Actions(driver);
        // we use the actions object to call the method drag and drop,
        // drag and drop takes two parameters, so the source and the target,
        // .build() to build this action, .perform() to perform this action.
        actions.dragAndDrop(image, box).build().perform();


        driver.quit();
    }
}
