package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.Driverfactory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.FileInputStream;
import java.util.Properties;

public class BaseTest {

    protected WebDriver driver;
    protected Properties prop;

    protected static final Logger logger =
            LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setup() throws Exception {

        logger.info("===== Test setup started =====");

        prop = new Properties();
        FileInputStream fis =
                new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);

        logger.info("Config file loaded");

        driver = Driverfactory.initDriver();
        logger.info("Browser initialized");

        driver.get(prop.getProperty("url"));
        logger.info("Navigated to URL: {}", prop.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        logger.info("===== Test teardown started =====");

        if (driver != null) {
            driver.quit();
            logger.info("Browser closed successfully");
        }
    }
}
