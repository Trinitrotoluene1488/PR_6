package com.demoqa.tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.demoqa.pages.UploadDownloadPage;
import com.demoqa.tests.BaseTest;

@Epic("Elements")
@Feature("Upload and Download")
public class UploadDownloadTest extends BaseTest {

    @Test(description = "Загрузка файла")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Your Name")
    public void shouldUploadFile() {
        var page = new UploadDownloadPage(driver, wait);
        page.open();
        String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\sample.txt";
        page.uploadFile(filePath);
        Assert.assertTrue(page.getUploadedFilePath().contains("sample.txt"),
            "Ожидалось подтверждение загрузки файла.");
    }
}