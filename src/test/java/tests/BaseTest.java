package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import utils.DriverConfig;
import utils.DriverFactory;

public class BaseTest {

    @BeforeEach
    void startDriver() {
        DriverFactory.createDriver(DriverConfig.getBrowser());
    }

    @AfterEach
    void finishDriver() {
        DriverFactory.quitDriver();
    }
}