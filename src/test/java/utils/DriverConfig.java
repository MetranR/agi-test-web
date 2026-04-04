package utils;

public class DriverConfig {

    public static String getBrowser() {
        return System.getProperty("browser", "chorme");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static String getWindowSize() {
        return System.getProperty("windowSize", "1920,1080");
    }

    public static boolean isCI() {
        return Boolean.parseBoolean(System.getProperty("ci", "false"));
    }
}
