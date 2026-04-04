package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/*
Devido ao uso de uma versão mais recente do Selenium (< 4.6):
Não estarei utilizando as dependência do 'WebDriverManager'
Essa classe de criação do Driver ficará responsável pelos navegadores desejados
Garantindo uso do driver conforme a execução e ambiente
Essa mesma abordagem favorece o paralelismo dos testes por conta do isolamento do 'ThreadLocal'
*/

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    public static void createDriver(String browser) {

        browser = DriverConfig.getBrowser();
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "firefox":
                System.out.println("Navegador: Firefox");
                driver = createFirefox();
                break;

            case "chrome":
                System.out.println("Navegador: Chrome");
                driver = createChrome();
                break;

            case "edge":
                System.out.println("Navegador: Edge");
                driver = createEdge();
                break;

            default:
                throw new IllegalArgumentException("Navegador inválido");
        }
        driverThread.set(driver);
    }

    private static WebDriver createFirefox() {
        FirefoxOptions options = new FirefoxOptions();

        if (DriverConfig.isHeadless()) {
            options.addArguments("-headless");
        }

        return new FirefoxDriver(options);
    }

    private static WebDriver createChrome() {
        ChromeOptions options = new ChromeOptions();

        if (DriverConfig.isHeadless()) {
            options.addArguments("--headless=new");
        }

        options.addArguments("--window-size=" + DriverConfig.getWindowSize());

        if (DriverConfig.isCI()) {
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        return new ChromeDriver(options);
    }

    private static WebDriver createEdge() {

        EdgeOptions options = new EdgeOptions();

        if (DriverConfig.isHeadless()) {
            options.addArguments("--headless=new");
        }

        options.addArguments("--window-size=" + DriverConfig.getWindowSize());

        if (DriverConfig.isCI()) {
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        return new EdgeDriver(options);
    }

    public static WebDriver getDriver() {
        return driverThread.get();
    }

    public static void quitDriver() {
        if (driverThread.get() != null) {
            driverThread.get().quit();
            driverThread.remove();
        }
    }
}