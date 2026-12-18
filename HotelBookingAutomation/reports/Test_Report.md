# Test Execution Report — Hotel Booking Automation

## 1. Executive Summary

| Metric | Value |
| :--- | :--- |
| **Project Name** | Hotel Booking Management System (`HotelBookingAutomation`) |
| **Application Under Test (AUT)** | Restful Booker Platform – Hotel Demo (`https://automationintesting.online/`) |
| **Test Suite** | `Hotel Booking Automation Suite` (`src/test/resources/testng.xml`) |
| **Execution Start** | `2026-12-17T11:52:22 IST` |
| **Execution End** | `2026-12-17T11:55:28 IST` |
| **Total Duration** | `186,506 ms` (~3m 06s) |
| **Total Tests Run** | 20 |
| **Passed** | 20 |
| **Failed** | 0 |
| **Skipped** | 0 |
| **Pass Rate** | **100.0%** |

---

## 2. Test Environment

| Component | Version / Configuration |
| :--- | :--- |
| **Operating System** | Windows |
| **Java JDK** | `21.0.9` (LTS) |
| **Selenium WebDriver** | `4.55.0` |
| **TestNG** | `7.12.0` |
| **Browser** | Google Chrome (Headless mode: `--headless=new`, `1920x1080`) |
| **Implicit Wait** | 5 seconds (`BaseTest.java`) |
| **Explicit Wait** | 10–15 seconds (`WebDriverWait` in validation & E2E flows) |

---

## 3. Reference Test Scenarios Mapping (`TC01`–`TC15`)

| Test ID | Scenario | Automated Test Class & Method | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- |
| **TC01** | Open hotel website | `HomePageTest.verifyURL` | Home page displayed (`automationintesting.online`) | PASS |
| **TC02** | Verify hotel name / title | `HomePageTest.verifyTitle` | Title contains `"Restful-booker-platform demo"` | PASS |
| **TC03** | Verify room section | `HomePageTest.verifyRoomSection`, `RoomBookingTest.verifyRoomCards` | Room section & 3 room cards displayed | PASS |
| **TC04** | Check room price | `RoomBookingTest.verifyRoomInformation` | Room names (`Single`, `Double`, `Suite`) & nightly prices displayed | PASS |
| **TC05** | Select a room | `RoomBookingTest.verifyBookButton`, `BookingEndToEndTest.completeBookingFlow` | `Book now` links present; room reservation page opens | PASS |
| **TC06** | Enter first name | `CustomerDetailsTest.enterCustomerName` / `BookingEndToEndTest` | First name / contact name accepted | PASS |
| **TC07** | Enter last name | `BookingEndToEndTest.completeBookingFlow` | Last name accepted | PASS |
| **TC08** | Enter email | `CustomerDetailsTest.enterCustomerEmail` / `BookingEndToEndTest` | Valid email accepted | PASS |
| **TC09** | Enter phone number | `CustomerDetailsTest.enterCustomerPhone` / `BookingEndToEndTest` | Phone number accepted | PASS |
| **TC10** | Select check-in date | `BookingEndToEndTest.completeBookingFlow` | Check-in date accepted (`+14 days` ISO date) | PASS |
| **TC11** | Select check-out date | `BookingEndToEndTest.completeBookingFlow` | Check-out date accepted (`+16 days` ISO date) | PASS |
| **TC12** | Submit booking | `BookingEndToEndTest.completeBookingFlow` | Booking processed via `Reserve Now` | PASS |
| **TC13** | Verify confirmation | `BookingEndToEndTest.completeBookingFlow` | `"Booking Confirmed"` displayed | PASS |
| **TC14** | Invalid email | `BookingValidationTest.emailDataTest` (`invalid-email`, `test@`) | `"must be a well-formed email address"` displayed | PASS |
| **TC15** | Empty mandatory fields | `BookingValidationTest.verifyEmptyMandatoryFieldsValidation` | Validation alerts displayed (`Firstname should not be blank`, etc.) | PASS |

---

## 4. Detailed TestNG Execution Results

### 4.1 `HomePageTest` (4/4 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyTitle()` | 1 | PASS | 102 ms | Observed title: `Restful-booker-platform demo` |
| `verifyURL()` | 2 | PASS | 80 ms | Verified `https://automationintesting.online/` |
| `verifyRoomSection()` | 3 | PASS | 734 ms | `#rooms` section displayed |
| `verifyContactSection()` | 4 | PASS | 638 ms | `#contact` section displayed |

### 4.2 `RoomBookingTest` (3/3 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyRoomCards()` | 1 | PASS | 1,033 ms | Found 3 `.room-card` elements |
| `verifyRoomInformation()` | 2 | PASS | 1,021 ms | Rooms: `Single`, `Double`, `Suite` with `per night` pricing |
| `verifyBookButton()` | 3 | PASS | 997 ms | Verified 3 `Book now` links in `#rooms` |

### 4.3 `CustomerDetailsTest` (5/5 Passed)

| Method | Priority | Status | Duration | Notes |
| :--- | :---: | :---: | :---: | :--- |
| `verifyContactFields()` | 1 | PASS | 681 ms | `#contact` form displayed |
| `enterCustomerName()` | 2 | PASS | 1,570 ms | Entered & verified `Rahul Sharma` |
| `enterCustomerEmail()` | 3 | PASS | 850 ms | Entered & verified `rahul@gmail.com` |
| `enterCustomerPhone()` | 4 | PASS | 1,080 ms | Entered & verified `98765432101` |
| `enterSubjectAndMessage()` | 5 | PASS | 1,557 ms | Entered & verified subject and description |

### 4.4 `BookingValidationTest` (7/7 Passed)

| Method | Parameters / Priority | Status | Duration | Observed Output |
| :--- | :--- | :---: | :---: | :--- |
| `emailDataTest` | `rahul@gmail.com` (P1) | PASS | 3,114 ms | Contact confirmation displayed (`Thanks for getting in touch`) |
| `emailDataTest` | `test@yahoo.com` (P1) | PASS | 3,107 ms | Contact confirmation displayed (`Thanks for getting in touch`) |
| `emailDataTest` | `abc@hotmail.com` (P1) | PASS | 2,407 ms | Contact confirmation displayed (`Thanks for getting in touch`) |
| `emailDataTest` | `invalid-email` (P1) | PASS | 2,350 ms | Alert: `must be a well-formed email address` |
| `emailDataTest` | `test@` (P1) | PASS | 3,012 ms | Alert: `must be a well-formed email address` |
| `verifyEmptyMandatoryFieldsValidation` | P2 | PASS | 3,797 ms | Alerts: `must not be empty`, `Firstname should not be blank`, `Lastname should not be blank`, size constraints |
| `verifyWebsiteTitle` | P3 | PASS | 75 ms | Non-null, non-empty page title verified |

### 4.5 `BookingEndToEndTest` (1/1 Passed)

| Method | Status | Duration | Notes |
| :--- | :---: | :---: | :--- |
| `completeBookingFlow()` | PASS | 7,159 ms | Navigated to room 1 reservation, filled guest details, submitted `Reserve Now`, observed `Booking Confirmed` |

