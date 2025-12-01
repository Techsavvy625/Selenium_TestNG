package com.example.framework.drivers;

import com.example.framework.config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver createInstance(String browserName) {
        boolean isHeadless = ConfigManager.getBoolean("headless", false);
        boolean remote = ConfigManager.getBoolean("remote.enabled", false);
        String remoteUrl = ConfigManager.get("remote.url");

        WebDriver driver;
        switch (browserName.toLowerCase()) {
            case "firefox": {
                FirefoxOptions options = new FirefoxOptions();
                options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                options.addArguments("--headless=new");
                populateProxy(options);
                driver = remote ? buildRemoteDriver(options, remoteUrl) : buildLocalFirefox(options);
                break;
            }
            case "edge": {
                EdgeOptions options = new EdgeOptions();
                options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                populateProxy(options);
                driver = remote ? buildRemoteDriver(options, remoteUrl) : buildLocalEdge(options);
                break;
            }
            case "safari": {
                SafariOptions options = new SafariOptions();
                driver = remote ? buildRemoteDriver(options, remoteUrl) : buildLocalSafari(options);
                break;
            }
            case "chrome":
            default: {
                ChromeOptions options = new ChromeOptions();
                options.setAcceptInsecureCerts(true);
                options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                options.addArguments("--disable-popup-blocking", "--disable-gpu", "--window-size=1920,1080");
                if (isHeadless) {
                    options.addArguments("--headless=new");
                }
                populateProxy(options);
                driver = remote ? buildRemoteDriver(options, remoteUrl) : buildLocalChrome(options);
                break;
            }
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigManager.getInt("implicit.wait", 5)));
        driver.manage().window().maximize();
        return driver;
    }

    private static <T extends org.openqa.selenium.MutableCapabilities> WebDriver buildRemoteDriver(T options, String remoteUrl) {
        try {
            return new RemoteWebDriver(new URL(remoteUrl), options);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid remote URL: " + remoteUrl, e);
        }
    }

    private static WebDriver buildLocalChrome(ChromeOptions options) {
        WebDriverManager.chromedriver().setup();
        return WebDriverManager.chromedriver().capabilities(options).create();
    }

    private static WebDriver buildLocalFirefox(FirefoxOptions options) {
        WebDriverManager.firefoxdriver().setup();
        return WebDriverManager.firefoxdriver().capabilities(options).create();
    }

    private static WebDriver buildLocalEdge(EdgeOptions options) {
        WebDriverManager.edgedriver().setup();
        return WebDriverManager.edgedriver().capabilities(options).create();
    }

    private static WebDriver buildLocalSafari(SafariOptions options) {
        return WebDriverManager.safaridriver().capabilities(options).create();
    }

    private static void populateProxy(org.openqa.selenium.MutableCapabilities options) {
        String proxyUrl = ConfigManager.get("proxy.url");
        if (proxyUrl != null && !proxyUrl.isBlank()) {
            Proxy proxy = new Proxy();
            proxy.setHttpProxy(proxyUrl);
            proxy.setSslProxy(proxyUrl);
            options.setCapability("proxy", proxy);
        }
    }
}

