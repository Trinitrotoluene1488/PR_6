package com.demoqa.tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.demoqa.pages.AlertsPage;

/**
 * Тесты для проверки функциональности алертов на сайте DemoQA
 * Проверяем различные типы алертов: confirm и prompt
 */
@Epic("Alerts, Frame & Windows")
@Feature("Alerts")
public class AlertsTest extends BaseTest {

    /**
     * Тест проверяет, что при отклонении confirm alert
     * отображается корректное сообщение
     */
    @Test(description = "Проверка отклонения confirm alert")
    @Severity(SeverityLevel.MINOR)
    public void shouldDismissConfirm() {
        // Создаем экземпляр страницы и открываем её
        AlertsPage alertsPage = new AlertsPage(driver, wait);
        alertsPage.open();
        
        // Открываем confirm alert и отклоняем его
        alertsPage.openConfirmAndDismiss();
        
        // Проверяем, что результат содержит информацию об отклонении
        String resultText = alertsPage.confirmText().toLowerCase();
        boolean containsCancelText = resultText.contains("cancelled") || resultText.contains("cancel");
        
        Assert.assertTrue(containsCancelText, 
            "Ожидался текст о выборе Cancel, но получен: " + alertsPage.confirmText());
    }

}