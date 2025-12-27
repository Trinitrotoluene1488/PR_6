package com.demoqa.tests;

import com.demoqa.pages.WindowsPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Alerts, Frame & Windows")
@Feature("Browser Windows")
public class WindowsTest extends BaseTest {

    @Test(description = "Открытие новой вкладки")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Your Name")
    public void shouldOpenNewTab() {
        WindowsPage page = new WindowsPage(driver, wait);
        page.open();
        String originalUrl = page.getCurrentWindowUrl();
        page.openNewTabAndVerifyTitle();
        String currentUrl = page.getCurrentWindowUrl();
        Assert.assertEquals(currentUrl, originalUrl, "Ожидалось возвращение к исходной вкладке.");
    }

    @Test(description = "Открытие нового окна")
    @Severity(SeverityLevel.NORMAL)
    public void shouldOpenNewWindow() {
        WindowsPage page = new WindowsPage(driver, wait);
        page.open();
        String originalUrl = page.getCurrentWindowUrl();
        page.openNewWindow();
        String currentUrl = page.getCurrentWindowUrl();
        Assert.assertEquals(currentUrl, originalUrl, "Ожидалось возвращение к исходному окну.");
    }

    @Test(description = "Открытие нового окна с сообщением")
    @Severity(SeverityLevel.NORMAL)
    public void shouldOpenNewWindowMessage() {
        WindowsPage page = new WindowsPage(driver, wait);
        page.open();
        String originalUrl = page.getCurrentWindowUrl();
        page.openNewWindowMessage();
        String currentUrl = page.getCurrentWindowUrl();
        Assert.assertEquals(currentUrl, originalUrl, "Ожидалось возвращение к исходному окну.");
    }

    @Test(description = "Проверка управления окнами")
    @Severity(SeverityLevel.MINOR)
    public void shouldVerifyWindowHandling() {
        WindowsPage page = new WindowsPage(driver, wait);
        page.open();
        String originalUrl = page.getCurrentWindowUrl();
        String originalTitle = page.getCurrentWindowTitle();
        
        page.openNewTabAndVerifyTitle();
        
        Assert.assertEquals(page.getCurrentWindowUrl(), originalUrl, "Ожидалось возвращение к исходному URL.");
        Assert.assertEquals(page.getCurrentWindowTitle(), originalTitle, "Ожидалось возвращение к исходному заголовку.");
    }
}
