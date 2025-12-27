package com.demoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.demoqa.pages.BasePage;

public class ButtonsPage extends BasePage {
    private final By doubleClickBtn = By.id("doubleClickBtn");
    private final By rightClickBtn = By.id("rightClickBtn");
    private final By dynamicClickBtn = By.xpath("//button[text()='Click Me']");
    private final By doubleClickMessage = By.id("doubleClickMessage");
    private final By rightClickMessage = By.id("rightClickMessage");
    private final By dynamicClickMessage = By.id("dynamicClickMessage");

    public ButtonsPage(WebDriver d, WebDriverWait w) { 
        super(d, w); 
    }

    @Step("Открыть страницу Buttons")
    public void open() { 
        driver.get("https://demoqa.com/buttons"); 
    }

    @Step("Выполнить двойной клик")
    public void doubleClick() {
        WebElement button = el(doubleClickBtn);
        Actions actions = new Actions(driver);
        actions.doubleClick(button).perform();
    }

    @Step("Выполнить правый клик")
    public void rightClick() {
        WebElement button = el(rightClickBtn);
        Actions actions = new Actions(driver);
        actions.contextClick(button).perform();
    }

    @Step("Выполнить обычный клик")
    public void dynamicClick() {
        click(dynamicClickBtn);
    }

    public String getDoubleClickMessage() { 
        return el(doubleClickMessage).getText(); 
    }
    
    public String getRightClickMessage() { 
        return el(rightClickMessage).getText(); 
    }
    
    public String getDynamicClickMessage() { 
        return el(dynamicClickMessage).getText(); 
    }
}