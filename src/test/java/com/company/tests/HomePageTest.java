package com.company.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePage() {

        String appUrl = System.getProperty(
            "app.baseUrl",
            "http://localhost:8080"
        );

        // Open Java application
        driver.get(appUrl);

        // Verify page heading
        String heading = driver.findElement(
            org.openqa.selenium.By.tagName("h1")
        ).getText();

        Assert.assertEquals(
            heading,
            "Welcome to My Java Application"
        );

        // Verify application message
        String message = driver.findElement(
            org.openqa.selenium.By.tagName("p")
        ).getText();

        Assert.assertEquals(
            message,
            "Application is running successfully!"
        );
    }

    @Test
    public void verifyHealthEndpoint() {

        String appUrl = System.getProperty(
            "app.baseUrl",
            "http://localhost:8080"
        );

        driver.get(appUrl + "/health");

        String response = driver.findElement(
            org.openqa.selenium.By.tagName("body")
        ).getText();

        Assert.assertEquals(
            response,
            "Application is healthy"
        );
    }
}