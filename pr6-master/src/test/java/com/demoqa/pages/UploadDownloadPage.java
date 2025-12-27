package com.demoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.demoqa.pages.BasePage;

public class UploadDownloadPage extends BasePage {
    private final By uploadFile = By.id("uploadFile");
    private final By uploadedFilePath = By.id("uploadedFilePath");

    public UploadDownloadPage(WebDriver d, WebDriverWait w) { 
        super(d, w); 
    }

    @Step("Открыть страницу Upload and Download")
    public void open() { 
        driver.get("https://demoqa.com/upload-download"); 
    }

    @Step("Загрузить файл")
    public void uploadFile(String filePath) {
        el(uploadFile).sendKeys(filePath);
    }

    public String getUploadedFilePath() { 
        return el(uploadedFilePath).getText(); 
    }
}