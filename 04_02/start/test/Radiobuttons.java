import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class Radiobuttons {
    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "/Users/Alison.Guerra/Downloads/chromedriver.exe");

        WebDriver driver = new ChromeDriver();

        driver.get("https://formy-project.herokuapp.com/radiobutton");

        // the first radio button is the only one that has id so ill find the radio button based on its id
        // <input class="form-check-input" type="radio" name="exampleRadios" id="radio-button-1" value="option1" checked="">
        WebElement radiobutton1 = driver.findElement(By.id("radio-button-1"));
        radiobutton1.click();

        // the second radio button there are no ids, classes, and the name that is shown is not unique
        // <input class="form-check-input" type="radio" name="exampleRadios" value="option2"> so ill use the value
        WebElement radiobutton2 = driver.findElement(By.cssSelector("input[value='option2']"));
        radiobutton2.click();

        // the third radio button is the same as the 2nd but for this example we'll use the Xpath
        // this is not the recommended but sometimes is the only option
        // <input class="form-check-input" type="radio" name="exampleRadios" value="option3">
        WebElement radiobutton3 = driver.findElement(By.xpath("/html/body/div/div[3]/input"));
        // what this xpath shows is the path of all the tag names used to get to that element.
        radiobutton3.click();

        driver.quit();
    }
}
