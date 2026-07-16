

package docker;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class DockerWithFirefox {

    @Test
    public void test2() throws MalformedURLException {
        // Use ChromeOptions (Selenium 4 standard)
        FirefoxOptions foptions = new FirefoxOptions();

        // Connect to Selenium Grid running in Docker
        URL url = new URL("http://localhost:4444/wd/hub");
        RemoteWebDriver driver = new RemoteWebDriver(url, foptions);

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