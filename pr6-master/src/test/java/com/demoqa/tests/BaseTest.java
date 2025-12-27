package com.demoqa.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import com.demoqa.utils.AllureAttachments;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

/**
 * Базовый класс для всех тестов
 * Содержит общую логику настройки и очистки WebDriver
 * Поддерживает запуск в разных браузерах (Chrome, Firefox)
 */
public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * Настройка WebDriver перед каждым тестом
     * @param browser тип браузера (chrome, firefox)
     * @param headless запуск в headless режиме
     */
    @Parameters({"browser","headless"})
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser,
                      @Optional("false") String headless) {
        // Создаем драйвер для указанного браузера
        driver = createDriver(browser, Boolean.parseBoolean(headless));
        
        // Настраиваем окно браузера
        driver.manage().window().maximize();
        
        // Устанавливаем таймауты
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        
        // Создаем WebDriverWait с таймаутом 15 секунд
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Создает экземпляр WebDriver для указанного браузера
     * @param browser тип браузера
     * @param headless запуск в headless режиме
     * @return настроенный WebDriver
     */
    private WebDriver createDriver(String browser, boolean headless) {
        switch (browser.toLowerCase()) {
            case "firefox" -> {
                // Настройка Firefox драйвера
                try {
                    WebDriverManager.firefoxdriver().setup();
                } catch (Exception e) {
                    System.err.println("WebDriverManager не смог скачать Firefox драйвер, используем Selenium Manager");
                }
                
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) firefoxOptions.addArguments("-headless");
                firefoxOptions.addArguments("--disable-dev-shm-usage");
                firefoxOptions.addArguments("--no-sandbox");
                firefoxOptions.addArguments("--disable-gpu");
                firefoxOptions.addArguments("--disable-extensions");
                
                return new FirefoxDriver(firefoxOptions);
            }
            default -> {
                // Настройка Chrome драйвера (по умолчанию)
                try {
                    WebDriverManager.chromedriver().setup();
                } catch (Exception e) {
                    System.err.println("WebDriverManager не смог скачать Chrome драйвер, используем Selenium Manager");
                }
                
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) chromeOptions.addArguments("--headless=new");
                
                // Опции для стабильной работы
                chromeOptions.addArguments("--disable-dev-shm-usage");
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-gpu");
                chromeOptions.addArguments("--disable-extensions");
                chromeOptions.addArguments("--disable-plugins");
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                chromeOptions.addArguments("--disable-web-security");
                chromeOptions.addArguments("--allow-running-insecure-content");
                chromeOptions.addArguments("--disable-features=VizDisplayCompositor");
                
                // Экспериментальные опции
                chromeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                chromeOptions.setExperimentalOption("useAutomationExtension", false);
                chromeOptions.setExperimentalOption("detach", true);
                
                return new ChromeDriver(chromeOptions);
            }
        }
    }

    /**
     * Очистка ресурсов после каждого теста
     * Делает скриншот при неудачном тесте и закрывает браузер
     * @param result результат выполнения теста
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Если тест завершился неудачно, делаем скриншот
        if (driver != null && !result.isSuccess()) {
            try {
                AllureAttachments.screenshot(driver, "Failure screenshot");
                AllureAttachments.pageSource(driver, "Page source on failure");
            } catch (Exception e) {
                System.err.println("Не удалось сделать скриншот: " + e.getMessage());
            }
        }
        
        // Закрываем браузер
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.err.println("Не удалось закрыть браузер: " + e.getMessage());
            }
        }
    }
}