package rahulshettyacademy;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileBrowserTest extends  MobileBaseTest {

    @Test
    public void browserTest() {
//        driver.get("https://google.com");
//        driver.findElement(By.name("q")).sendKeys("Rahul shetty academy");
//        driver.findElement(By.name("q")).sendKeys(Keys.ENTER);

        driver.get("https://rahulshettyacademy.com/angularAppdemo/");
        driver.findElement(By.cssSelector("span.navbar-toggler-icon")).click();
        driver.findElement(By.xpath("//li/a[@routerlink=\"/products\"]")).click();
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 1000)", "");

        Assert.assertEquals(driver.findElement(By.cssSelector("a[href*='/products/3']")).getText(),
                "Devops");
    }
}
