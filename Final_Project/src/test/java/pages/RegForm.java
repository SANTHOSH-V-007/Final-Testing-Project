package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RegForm {
    
    WebDriver driver;
    WebDriverWait wait;
    
    // Locators
    By firstName = By.id("vfb-5");
    By lastName = By.id("vfb-7");
    By genderMale = By.id("vfb-31-1");
    By genderFemale = By.id("vfb-31-2");
    By genderOther = By.id("vfb-31-3");
    By streetAddress = By.id("vfb-13-address");
    By city = By.id("vfb-13-city");
    By state = By.id("vfb-13-state");
    By postalCode = By.id("vfb-13-zip");
    By countryDropdown = By.id("vfb-13-country");
    By email = By.id("vfb-14");
    By date = By.id("vfb-18");
    By convenientTime = By.id("vfb-19");
    By mobileNumber = By.id("vfb-20");
    By courseCheckboxes = By.cssSelector("input[name='vfb-20[]']");
    By query = By.id("vfb-23");
    By verification = By.id("vfb-3");
    By submitButton = By.id("vfb-4");
    By successMessage = By.className("elementor-message-success");
    By errorMessage = By.className("elementor-message-danger");

    public RegForm(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        System.out.println("✓ Registration Form page object initialized");
    }

    public void enterFirstName(String firstNameValue) {
        System.out.println("Entering First Name: " + firstNameValue);
        driver.findElement(firstName).sendKeys(firstNameValue);
        System.out.println("✓ First Name entered successfully");
    }

    public void enterLastName(String lastNameValue) {
        System.out.println("Entering Last Name: " + lastNameValue);
        driver.findElement(lastName).sendKeys(lastNameValue);
        System.out.println("✓ Last Name entered successfully");
    }

    public void selectGender(String gender) {
        System.out.println("Selecting Gender: " + gender);
        switch (gender.toLowerCase()) {
            case "male":
                driver.findElement(genderMale).click();
                break;
            case "female":
                driver.findElement(genderFemale).click();
                break;
            case "other":
                driver.findElement(genderOther).click();
                break;
        }
        System.out.println("✓ Gender selected successfully");
    }

    public void enterStreetAddress(String address) {
        System.out.println("Entering Street Address: " + address);
        driver.findElement(streetAddress).sendKeys(address);
        System.out.println("✓ Street Address entered successfully");
    }

    public void enterCity(String cityName) {
        System.out.println("Entering City: " + cityName);
        driver.findElement(city).sendKeys(cityName);
        System.out.println("✓ City entered successfully");
    }

    public void enterState(String stateName) {
        System.out.println("Entering State: " + stateName);
        driver.findElement(state).sendKeys(stateName);
        System.out.println("✓ State entered successfully");
    }

    public void enterPostalCode(String zipCode) {
        System.out.println("Entering Postal Code: " + zipCode);
        driver.findElement(postalCode).sendKeys(zipCode);
        System.out.println("✓ Postal Code entered successfully");
    }

    public void selectCountry(String countryName) {
        System.out.println("Selecting Country: " + countryName);
        Select countrySelect = new Select(driver.findElement(countryDropdown));
        countrySelect.selectByVisibleText(countryName);
        System.out.println("✓ Country selected successfully");
    }

    public void enterEmail(String emailAddress) {
        System.out.println("Entering Email: " + emailAddress);
        driver.findElement(email).sendKeys(emailAddress);
        System.out.println("✓ Email entered successfully");
    }

    public void enterDate(String dateValue) {
        System.out.println("Entering Date: " + dateValue);
        driver.findElement(date).sendKeys(dateValue);
        System.out.println("✓ Date entered successfully");
    }

    public void enterConvenientTime(String time) {
        System.out.println("Entering Convenient Time: " + time);
        driver.findElement(convenientTime).sendKeys(time);
        System.out.println("✓ Convenient Time entered successfully");
    }

    public void enterMobileNumber(String mobile) {
        System.out.println("Entering Mobile Number: " + mobile);
        driver.findElement(mobileNumber).sendKeys(mobile);
        System.out.println("✓ Mobile Number entered successfully");
    }

    public void selectCourse(String[] courses) {
        System.out.println("Selecting Courses: " + String.join(", ", courses));
        List<WebElement> courseOptions = driver.findElements(courseCheckboxes);
        for (WebElement course : courseOptions) {
            String courseValue = course.getAttribute("value");
            for (String selectedCourse : courses) {
                if (courseValue.equalsIgnoreCase(selectedCourse)) {
                    course.click();
                    System.out.println("  ✓ Selected course: " + selectedCourse);
                    break;
                }
            }
        }
        System.out.println("✓ Courses selection completed");
    }

    public void enterQuery(String queryText) {
        System.out.println("Entering Query: " + queryText);
        driver.findElement(query).sendKeys(queryText);
        System.out.println("✓ Query entered successfully");
    }

    public void enterVerification(String verificationCode) {
        System.out.println("Entering Verification Code: " + verificationCode);
        driver.findElement(verification).sendKeys(verificationCode);
        System.out.println("✓ Verification Code entered successfully");
    }

    public void clickSubmit() {
        System.out.println("Clicking Submit button...");
        driver.findElement(submitButton).click();
        System.out.println("✓ Submit button clicked");
    }

    public String getSuccessMessage() {
        String message = driver.findElement(successMessage).getText();
        System.out.println("Success Message: " + message);
        return message;
    }

    public String getErrorMessage() {
        String message = driver.findElement(errorMessage).getText();
        System.out.println("Error Message: " + message);
        return message;
    }

    public boolean isFormSubmitted() {
        try {
            boolean isSubmitted = driver.findElement(successMessage).isDisplayed();
            System.out.println("Form Submission Status: " + (isSubmitted ? "SUCCESS" : "FAILED"));
            return isSubmitted;
        } catch (Exception e) {
            System.out.println("Form Submission Status: FAILED - No success message found");
            return false;
        }
    }

    public void printFormStatus() {
        System.out.println("\n=== FORM STATUS ===");
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());
        
        try {
            if (driver.findElement(successMessage).isDisplayed()) {
                System.out.println("Status: Registration Successful");
                System.out.println("Message: " + getSuccessMessage());
            }
        } catch (Exception e) {
            // Success message not found, check for error
        }
        
        try {
            if (driver.findElement(errorMessage).isDisplayed()) {
                System.out.println("Status: Registration Failed");
                System.out.println("Error: " + getErrorMessage());
            }
        } catch (Exception e) {
            System.out.println("Status: Form submitted but no confirmation message found");
        }
        System.out.println("===================\n");
    }
}