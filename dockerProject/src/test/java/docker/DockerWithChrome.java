

package docker;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class DockerWithChrome {

    @Test
    public void test1() throws MalformedURLException {
        // Use ChromeOptions (Selenium 4 standard)
<<<<<<< HEAD
        ChromeOptions options = new ChromeOptions();
=======
        ChromeOptions options = new ChromeOptions()
>>>>>>> 360e2d8 (commit changes)

        // Connect to Selenium Grid running in Docker
        URL url = new URL("http://localhost:4444/wd/hub");
        RemoteWebDriver driver = new RemoteWebDriver(url, options);

        // Navigate and validate
        driver.get("https://opensource-demo.orangehrmlive.com/");
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);

        // Simple assertion
        assert title.contains("OrangeHRM") : "Title does not contain 'OrangeHRM'";

        // Close browser
        driver.quit();
    }
}