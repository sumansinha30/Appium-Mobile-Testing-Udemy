package rahulshettyacademy;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

public class AppiumBasics extends BaseTest {

    @Test
    public void WifiSettingsName() throws URISyntaxException, MalformedURLException {

        //Code to start the Server
        /*AppiumDriverLocalService service = new AppiumServiceBuilder()
                .withAppiumJS(new File("C://Users//10826189//AppData//Roaming//npm//node_modules//appium//build//lib//main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723).build();
        service.start();

        //Appium code -> Appium server -> Mobile
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 9 Pro API 36.0");
        options.setApp("C://Users//10826189//OneDrive - LTIMindtree//Desktop//Appium//src//test//java//resources//General-Store.apk");
        AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(), options);*/

        //Actual automation
        //xpath, id, accessibiltyId, classname, androidUIAutomator
        driver.findElement(AppiumBy.accessibilityId("Preference")).click();
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
        driver.findElement(AppiumBy.id("android:id/checkbox")).click();
        driver.findElement(AppiumBy.xpath("//android.widget.LinearLayout[2]")).click();
        String alertText = driver.findElement(AppiumBy.id("android:id/alertTitle")).getText();
        Assert.assertEquals(alertText, "WiFi settings");
        driver.findElement(AppiumBy.id("android:id/edit")).sendKeys("Rahul Wifi");
        driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click();

    }
}
