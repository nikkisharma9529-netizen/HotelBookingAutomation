package com.hotel.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class RoomBookingTest extends BaseTest {

    @Test(priority = 1)
    public void verifyRoomCards() {
        List<WebElement> rooms = driver.findElements(
                By.cssSelector(".room-card")
        );
        System.out.println(
                "Total rooms: " + rooms.size()
        );
        Assert.assertTrue(
                rooms.size() > 0,
                "No room cards displayed"
        );
    }

    @Test(priority = 2)
    public void verifyRoomInformation() {
        List<WebElement> roomNames = driver.findElements(
                By.cssSelector(".room-card h3")
        );
        for (WebElement room : roomNames) {
            System.out.println(
                    "Room Name: " + room.getText()
            );
        }
        Assert.assertTrue(
                roomNames.size() > 0,
                "Room names not displayed"
        );
    }

    @Test(priority = 3)
    public void verifyBookButton() {
        List<WebElement> buttons = driver.findElements(
                By.xpath("//button[contains(text(),'Book')]")
        );
        Assert.assertTrue(
                buttons.size() > 0,
                "Book button not found"
        );
        System.out.println("Book button verified");
    }
}
