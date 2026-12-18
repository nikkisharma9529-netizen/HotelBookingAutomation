# Bug Report — Hotel Booking Automation (`automationintesting.online`)

**Project:** Hotel Booking Management System (`HotelBookingAutomation`)  
**Application Under Test:** `https://automationintesting.online/` (Restful Booker Platform – Hotel Demo)  
**Reported Date:** 2026-12-17  
**Environment:** Windows, Java 21.0.9, Selenium WebDriver 4.55.0, TestNG 7.12.0, Google Chrome (Headless)

---

## Summary of Findings

| Bug ID | Summary | Severity | Priority | Status |
| :--- | :--- | :---: | :---: | :--- |
| **BUG-001** | Contact form fields lack `name` attributes (`name=""`), breaking `input[name='...']` locators | High | High | Open (Worked around using `#id`) |
| **BUG-002** | Room cards use `h5.card-title` and `a.btn-primary` instead of `h3` and `<button>` | Medium | Medium | Open (Worked around in `RoomBookingTest`) |
| **BUG-003** | Reservation form validation displays duplicate and ambiguous error messages | Low | Medium | Open |
| **BUG-004** | Home page `#booking` check-in/check-out date inputs lack `id` and `name` attributes | Low | Low | Open |
| **BUG-005** | Public demo environment shares persistent booking state across sessions | Info | Low | Known Demo Limitation |

---

## Detailed Bug Descriptions

### BUG-001: Contact Form Inputs Have Empty `name` Attributes
- **Severity:** High  
- **Priority:** High  
- **Module:** Customer Details / Contact Form (`#contact`)  
- **Description:**  
  All inputs in the `#contact` form (`#name`, `#email`, `#phone`, `#subject`, `#description`) render with `name=""` in the live DOM, even though standard form semantics and the project reference specification expect `input[name='name']`, `input[name='email']`, `input[name='phone']`, `input[name='subject']`, and `textarea[name='description']`.
- **Steps to Reproduce:**  
  1. Navigate to `https://automationintesting.online/`.  
  2. Scroll to `#contact`.  
  3. Inspect the `<input>` and `<textarea>` elements inside `#contact`.  
- **Expected Result:** Form controls have descriptive `name` attributes (`name="name"`, `name="email"`, etc.).  
- **Actual Result:** All five fields have `name=""` and can only be uniquely targeted via `id` (`#name`, `#email`, `#phone`, `#subject`, `#description`).  
- **Resolution in Automation:** Updated `CustomerDetailsTest` and `BookingValidationTest` to use `By.id(...)`.

---

### BUG-002: Room Card Headings and Booking Triggers Differ from Reference Specification
- **Severity:** Medium  
- **Priority:** Medium  
- **Module:** Room Availability / Room Selection (`#rooms`)  
- **Description:**  
  The live `#rooms` section renders room titles using `h5.card-title` and room booking triggers as `<a class="btn btn-primary">Book now</a>` links rather than `.room-card h3` and `<button>Book</button>`.
- **Steps to Reproduce:**  
  1. Navigate to `https://automationintesting.online/`.  
  2. Inspect `.room-card` elements under `#rooms`.  
- **Expected Result:** Room titles under `h3` and booking trigger as `<button>`.  
- **Actual Result:** Room titles are `h5.card-title` (`Single`, `Double`, `Suite`) and triggers are `<a>` tags linking to `/reservation/{id}?checkin=...&checkout=...`.  
- **Resolution in Automation:** Updated `RoomBookingTest` to query `.room-card h5.card-title` and `//section[@id='rooms']//a[contains(text(),'Book')]`.

---

### BUG-003: Reservation Form Displays Duplicate & Unlabeled Validation Messages on Empty Submit
- **Severity:** Low  
- **Priority:** Medium  
- **Module:** Booking Validation (`/reservation/{id}`)  
- **Description:**  
  Submitting the reservation form without entering `firstname`, `lastname`, `email`, or `phone` produces a single `.alert.alert-danger` container with duplicate `"must not be empty"` messages and generic `"size must be between..."` messages that do not specify which field failed validation.
- **Steps to Reproduce:**  
  1. Navigate to `https://automationintesting.online/`.  
  2. Click `Book now` on any room (e.g., `/reservation/1`).  
  3. Click `Reserve Now` (`#doReservation`) to open the guest details form.  
  4. Leave all fields blank and click `Reserve Now` again.  
- **Expected Result:** Clear, field-specific validation messages with no duplicates.  
- **Actual Result:** Alert displays:  
  `must not be empty | Lastname should not be blank | size must be between 3 and 18 | size must be between 11 and 21 | Firstname should not be blank | must not be empty | size must be between 3 and 30` (in varying order).

---

### BUG-004: Home Page `#booking` Date Inputs Lack `id` and `name` Attributes
- **Severity:** Low  
- **Priority:** Low  
- **Module:** Room Availability (`#booking`)  
- **Description:**  
  The Check-In and Check-Out `<input class="form-control">` elements in the `#booking` availability bar have empty `id` attributes (`id=""`) and no `name` attribute, making them indistinguishable without positional CSS/XPath indexing.
- **Steps to Reproduce:**  
  1. Navigate to `https://automationintesting.online/`.  
  2. Inspect the two date `<input>` elements in `#booking`.  
- **Expected Result:** Unique `id` and `name` attributes (e.g., `id="checkin"`, `id="checkout"`).  
- **Actual Result:** Both inputs have `id=""` and `class="form-control"`.

---

### BUG-005: Shared Public Demo State Causes Date-Conflict Risk on Default Dates
- **Severity:** Info  
- **Priority:** Low  
- **Module:** Booking End-to-End Flow  
- **Description:**  
  Because `automationintesting.online` is a shared public sandbox, default check-in/check-out dates (`today` to `today + 1`) may already be reserved by other users, which can block end-to-end booking confirmation on default dates.
- **Resolution in Automation:** `BookingEndToEndTest` selects future dates (`LocalDate.now().plusDays(14)` to `+16`) to avoid collisions during automated regression runs.
