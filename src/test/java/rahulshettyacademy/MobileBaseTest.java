package rahulshettyacademy;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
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

public class MobileBaseTest {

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
        //options.setChromedriverExecutable(System.getProperty("user.dir") + "\\src\\test\\java\\resources\\chromedriver.exe");


        options.setCapability("browserName", "Chrome");
        //options.setCapability("appium:skipServerInstallation", true);
        options.setCapability("appium:newCommandTimeout", 120);
        return options;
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
