package com.hotel.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class BookingEndToEndTest extends BaseTest {

    @Test
    public void completeBookingFlow() {
        WebDriverWait wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(15)
        );

        // Step 1: Verify website
        Assert.assertTrue(
            driver.getCurrentUrl().contains(
                "automationintesting"
            )
        );

        // Step 2: Navigate to rooms
        driver.findElement(By.id("rooms")).click();

        // Step 3: Wait for room section
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("rooms")
            )
        );

        System.out.println("Room section opened");

        // Step 4: Verify room information
        Assert.assertTrue(
            driver.findElement(By.id("rooms"))
                .isDisplayed()
        );

        // Step 5: Booking interaction
        // Add the actual room-booking locators
        // after inspecting the live application.

        System.out.println(
            "Initial booking flow checks completed"
        );
    }
}
