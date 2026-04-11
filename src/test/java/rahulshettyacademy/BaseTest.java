package rahulshettyacademy;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class BaseTest {

    public AppiumDriverLocalService service;
    public AndroidDriver driver;

    @BeforeClass
    public void ConfigureAppium() throws URISyntaxException, MalformedURLException {
        //Code to start the Server
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File("C://Users//Acer//AppData//Roaming//npm//node_modules//appium//build//lib//main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723)
                .withArgument(GeneralServerFlag.ALLOW_INSECURE, "*:chromedriver_autodownload")
                .withArgument(GeneralServerFlag.LOG_LEVEL, "debug").build();
        service.start();

        //Appium code -> Appium server -> Mobile
        UiAutomator2Options options = getUiAutomator2Options();


        driver = new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    private static UiAutomator2Options getUiAutomator2Options() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 8 Pro API 37.0");
        //options.setApp(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\ApiDemos-debug.apk");
        options.setApp(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\General-Store.apk");

        // Helpful for hybrid (optional but recommended)
        options.setCapability("appium:autoWebview", false); // we will switch manually
        //options.setCapability("appium:skipServerInstallation", true);
        options.setCapability("appium:newCommandTimeout", 120);
        return options;
    }

    public void longPressAction(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
                ImmutableMap.of("elementId", ((RemoteWebElement) element).getId(), "duration", 2000));
    }

    public void scrollToEndAction() {
        boolean canScrollMore = true;
        do{
            canScrollMore = (boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                    "left", 100, "top", 100, "width", 200, "height", 200,
                    "direction", "down",
                    "percent", 1.0
            ));
        } while(canScrollMore);
    }

    public void scrollToElement(WebElement element, String direction, double percent) {
        boolean canScrollMore = true;
        do{
            canScrollMore = (boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
                    "elementId", ((RemoteWebElement) element).getId(),
                    "direction", direction,
                    "percent", percent
            ));
        } while(canScrollMore);
    }

    public void DragDrop(WebElement element, Integer endX, Integer endY) {
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "endX", 714,
                "endY", 714
        ));;
    }

    public void swipeAction(WebElement element, String direction, double percent) {
        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "direction", direction,
                "percent", percent
        ));
    }

    public Double getFormattedAmount(String amount) {
        Double price = Double.parseDouble(amount.substring(1));
        return price;
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
        service.stop();
    }
}
