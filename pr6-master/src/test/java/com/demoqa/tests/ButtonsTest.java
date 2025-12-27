package com.demoqa.tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.demoqa.pages.ButtonsPage;
import com.demoqa.tests.BaseTest;

@Epic("Elements")
@Feature("Buttons")
public class ButtonsTest extends BaseTest {

    @Test(description = "Двойной клик на кнопке")
    @Severity(SeverityLevel.NORMAL)
    @Owner("Your Name")
    public void shouldPerformDoubleClick() {
        var page = new ButtonsPage(driver, wait);
        page.open();
        page.doubleClick();
        Assert.assertTrue(page.getDoubleClickMessage().contains("double click"),
            "Ожидалось сообщение о двойном клике.");
    }

    @Test(description = "Правый клик на кнопке")
    @Severity(SeverityLevel.NORMAL)
    public void shouldPerformRightClick() {
        var page = new ButtonsPage(driver, wait);
        page.open();
        page.rightClick();
        Assert.assertTrue(page.getRightClickMessage().contains("right click"),
            "Ожидалось сообщение о правом клике.");
    }

    @Test(description = "Обычный клик на динамической кнопке")
    @Severity(SeverityLevel.NORMAL)
    public void shouldPerformDynamicClick() {
        var page = new ButtonsPage(driver, wait);
        page.open();
        page.dynamicClick();
        Assert.assertTrue(page.getDynamicClickMessage().contains("dynamic click"),
            "Ожидалось сообщение о динамическом клике.");
    }
}