package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Базовый класс для всех Page Object классов
 * Содержит общие методы для работы с элементами страницы
 */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Конструктор базового класса
     * @param driver экземпляр WebDriver
     * @param wait экземпляр WebDriverWait
     */
    protected BasePage(WebDriver driver, WebDriverWait wait) { 
        this.driver = driver; 
        this.wait = wait; 
    }
    
    /**
     * Получает видимый элемент по локатору
     * Ждет, пока элемент станет видимым на странице
     * @param locator локатор элемента
     * @return WebElement найденный элемент
     */
    protected WebElement el(By locator) { 
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)); 
    }
    
    /**
     * Кликает по элементу с дополнительными проверками
     * Прокручивает к элементу и использует JavaScript клик при необходимости
     * @param locator локатор элемента для клика
     */
    protected void click(By locator) { 
        try {
            // Ждем, пока элемент станет видимым
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            
            // Прокручиваем к элементу
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
            
            // Ждем, пока элемент станет кликабельным
            element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            
            // Пробуем обычный клик, если не получается - используем JavaScript
            try {
                element.click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            }
        } catch (Exception e) {
            throw new RuntimeException("Не удалось кликнуть по элементу: " + locator, e);
        }
    }
    
    /**
     * Вводит текст в поле ввода
     * Сначала очищает поле, затем вводит новый текст
     * @param locator локатор поля ввода
     * @param text текст для ввода
     */
    protected void type(By locator, String text) { 
        WebElement element = el(locator);
        element.clear(); 
        element.sendKeys(text); 
    }
}