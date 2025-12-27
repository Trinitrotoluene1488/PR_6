package com.demoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object для страницы Alerts на сайте DemoQA
 * Содержит методы для работы с различными типами алертов
 */
public class AlertsPage extends BasePage {
    
    // Локаторы для кнопок алертов
    private final By alertButton = By.id("alertButton");
    private final By confirmButton = By.id("confirmButton");
    
    // Локаторы для результатов
    private final By confirmResult = By.id("confirmResult");

    /**
     * Конструктор для создания экземпляра AlertsPage
     * @param driver экземпляр WebDriver
     * @param wait экземпляр WebDriverWait
     */
    public AlertsPage(WebDriver driver, WebDriverWait wait) { 
        super(driver, wait); 
    }

    @Step("Открыть страницу Alerts")
    public void open() { 
        driver.get("https://demoqa.com/alerts");
        
        // Ждем полной загрузки страницы
        try {
            Thread.sleep(2000);
            // Ждем, пока хотя бы одна кнопка станет видимой
            wait.until(ExpectedConditions.presenceOfElementLocated(alertButton));
        } catch (Exception e) {
            System.err.println("Предупреждение: страница может быть не полностью загружена: " + e.getMessage());
        }
    }

    /**
     * Открывает простой alert и принимает его
     */
    @Step("Открыть и принять простой alert")
    public void openAlertAndAccept() {
        click(alertButton);
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    /**
     * Открывает confirm alert и отклоняет его
     * Ждет появления результата на странице
     */
    @Step("Открыть confirm и выполнить dismiss")
    public void openConfirmAndDismiss() {
        try {
            // Ждем полной загрузки страницы
            Thread.sleep(2000);
            
            // Ждем, пока кнопка станет видимой и кликабельной
            WebElement confirmBtnElement = wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
            
            // Кликаем по кнопке confirm
            confirmBtnElement.click();
            
            // Ждем появления alert и отклоняем его
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.dismiss();
            
            // Ждем, пока результат появится на странице
            wait.until(ExpectedConditions.presenceOfElementLocated(confirmResult));
            
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при работе с confirm alert: " + e.getMessage(), e);
        }
    }

    /**
     * Получает текст результата после работы с confirm alert
     * @return текст результата
     */
    public String confirmText() { 
        return el(confirmResult).getText(); 
    }
}