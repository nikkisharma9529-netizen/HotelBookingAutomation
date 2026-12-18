package com.hotel.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyTitle() {
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
        Assert.assertTrue(
                title.toLowerCase().contains("restful"),
                "Incorrect page title"
        );
    }

    @Test(priority = 2)
    public void verifyURL() {
        String url = driver.getCurrentUrl();
        Assert.assertTrue(
                url.contains("automationintesting"),
                "Incorrect website URL"
        );
        System.out.println("URL verified");
    }

    @Test(priority = 3)
    public void verifyRoomSection() {
        boolean roomDisplayed = driver.findElement(
                By.id("rooms")
        ).isDisplayed();
        Assert.assertTrue(
                roomDisplayed,
                "Room section is not displayed"
        );
        System.out.println("Room section verified");
    }

    @Test(priority = 4)
    public void verifyContactSection() {
        boolean contactDisplayed = driver.findElement(
                By.id("contact")
        ).isDisplayed();
        Assert.assertTrue(
                contactDisplayed,
                "Contact section is not displayed"
        );
        System.out.println("Contact section verified");
    }
}
