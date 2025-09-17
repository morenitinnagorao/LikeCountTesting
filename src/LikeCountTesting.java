import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LikeCountTesting {

    public static void main(String[] args) throws InterruptedException {
       
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Step 1: Open Facebook 
        driver.get("https://www.facebook.com/");
        Thread.sleep(5000);

        
        driver.get("https://www.facebook.com/adsmanager/");
        Thread.sleep(5000);

        // Step 3: Locate the likes count element

        WebElement likeCount = driver.findElement(By.xpath("//span[contains(text(),'Likes')]"));

        String likesText = likeCount.getText();
        System.out.println("Likes Count Shown: " + likesText);

        // Step 4: Validation (dummy check)
        String expectedLikes = "500";  
        if (likesText.equals(expectedLikes)) {
            System.out.println("Like count is correct!");
        } else {
            System.out.println("Like count mismatch! Expected: " + expectedLikes + ", Found: " + likesText);
        }

        driver.quit();
    }
}
