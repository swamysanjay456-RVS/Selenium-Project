import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumAssignment {
    static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        System.out.println(driver.getTitle());
        Thread.sleep(2000);
        // Get all usernames text
        String users = driver.findElement(By.id("login_credentials")).getText();
        // Split text line by line
        String[] userList = users.split("\n");
        // Capture standard_user
        String username = userList[1];
        // Paste into username field
        driver.findElement(By.id("user-name")).sendKeys(username);
String passwordText = driver.findElement(By.id("password")).getText();
String password = passwordText.split("\n")[1];

driver.findElement(By.id("password")).sendKeys(password);
driver.findElement(By.id("login-button")).click();


        driver.quit();

    }
}
