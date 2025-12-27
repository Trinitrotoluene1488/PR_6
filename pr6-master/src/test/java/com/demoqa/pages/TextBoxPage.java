package com.demoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.demoqa.pages.BasePage;

public class TextBoxPage extends BasePage {
    private final By userName = By.id("userName");
    private final By userEmail = By.id("userEmail");
    private final By currentAddress = By.id("currentAddress");
    private final By permanentAddress = By.id("permanentAddress");
    private final By submit = By.id("submit");
    private final By output = By.id("output");

    public TextBoxPage(WebDriver d, WebDriverWait w) { 
        super(d, w); 
    }

    @Step("Открыть страницу Text Box")
    public void open() { 
        try {
            driver.get("https://demoqa.com/text-box");
        } catch (Exception e) {
            System.err.println("Не удалось загрузить demoqa.com: " + e.getMessage());
            System.err.println("Проверьте интернет-соединение или используйте локальный тест");
            throw e;
        }
    }

    @Step("Заполнить форму (name={name}, email={email})")
    public void fill(String name, String email, String curr, String perm) {
        type(userName, name);
        type(userEmail, email);
        type(currentAddress, curr);
        type(permanentAddress, perm);
        click(submit);
    }

    public boolean isOutputVisible() { 
        return el(output).isDisplayed(); 
    }
    
    public String getResult() {
        return el(output).getText();
    }
    
    public String emailFieldClass() { 
        return driver.findElement(userEmail).getAttribute("class"); 
    }
}