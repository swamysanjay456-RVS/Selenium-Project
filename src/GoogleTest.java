import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleTest {

        static void main(String[] args) throws InterruptedException {
            WebDriver driver = new ChromeDriver();
            driver.get("https://www.google.com");
            WebElement SearchBox= driver.findElement(By.name("q"));
            SearchBox.sendKeys("selenium");
            SearchBox.submit();
            Thread.sleep(2000);
            System.out.println("Page Title is: " + driver.getTitle());
            driver.quit();

        }
    }


