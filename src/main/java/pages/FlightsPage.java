//package pages;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class FlightsPage {
//
//    WebDriver driver;
//    WebDriverWait wait;
//
//    public FlightsPage(WebDriver driver) {
//        this.driver = driver;
//        PageFactory.initElements(driver, this);
//        
//        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//    }
//    @FindBy(xpath="//img[@src='https://phptravels.net/uploads/global/logo.png']")WebElement flex;
//    
//    @FindBy(xpath="//span[text()='Services']")WebElement servicesMenu;
//
//    @FindBy(xpath="//a[contains(@href,'/flights')]")WebElement flightsBooking;
//    
//    @FindBy(id="page-loader")
//    WebElement pageLoader;
//
//    @FindBy(xpath="//input[@placeholder='Departure City or Airport']")
//    WebElement fromCity;
//
//    @FindBy(xpath="//input[@placeholder='Arrival City or Airport']")
//    WebElement toCity;
//      
//    @FindBy(xpath="//button[@type='submit' and contains(@class,'btn')]")
//    WebElement searchFlightsBtn;
//    
//    
//    @FindBy(xpath="(//button[.//span[text()='Book Now']])[1]")
//    WebElement firstBookNowButton;
//    
//    @FindBy(xpath="//label[@for='booking_for_someone_else']")
//    WebElement bookingForSomeoneElseCheckbox;
//    
//    @FindBy(xpath="(//select[contains(@class,'select')])[1]")
//    WebElement titleDropdown;
//    
//    @FindBy(xpath="//input[contains(@x-model,'first_name')]")
//    WebElement firstName;
//
//    @FindBy(xpath="//input[contains(@x-model,'last_name')]")
//    WebElement lastName;
//
//    @FindBy(xpath="//select[contains(@x-model,'nationality')]")
//    WebElement nationalityDropdown;
//
//    @FindBy(xpath="//select[contains(@x-model,'birth_day')]")
//    WebElement birthDay;
//
//    @FindBy(xpath="//select[contains(@x-model,'birth_month')]")
//    WebElement birthMonth;
//
//    @FindBy(xpath="//select[contains(@x-model,'birth_year')]")
//    WebElement birthYear;
//
//    @FindBy(xpath="//input[contains(@x-model,'passport')]")
//    WebElement passportNumber;
// 
//    @FindBy(id="terms_accepted")
//    WebElement termsCheckbox;
//
//  
//    @FindBy(xpath = "//button[contains(@class,'btn') and contains(.,'Confirm Booking')]")
//    WebElement confirmBookingBtn;
//    public void flexbtn()
//    {
//    	wait.until(ExpectedConditions.invisibilityOf(pageLoader));
//    	flex.click();
//    }
//    
//    
//    public void clickFlightsService() {
//
//        Actions actions = new Actions(driver);
//
//        wait.until(ExpectedConditions.visibilityOf(servicesMenu));
//
//        actions.moveToElement(servicesMenu).perform();
//
//        wait.until(ExpectedConditions.elementToBeClickable(flightsBooking))
//            .click();
//    }
//    public void waitForLoader() {
//        wait.until(ExpectedConditions.invisibilityOf(pageLoader));
//    }
//
//    public void enterDepartureCity(String city) {
//
//        wait.until(ExpectedConditions.invisibilityOf(pageLoader));
//
//        WebElement dropdown = wait.until(
//                ExpectedConditions.elementToBeClickable(fromCity)
//        );
//
//        dropdown.click();
//        dropdown.clear();
//        dropdown.sendKeys(city);
//
//        WebElement option = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//span[text()='" + city + "']")
//                )
//        );
//
//        option.click();
//    }
//    public void enterArrivalCity(String city) {
//
//        wait.until(ExpectedConditions.invisibilityOf(pageLoader));
//
//        WebElement dropdown = wait.until(
//                ExpectedConditions.elementToBeClickable(toCity)
//        );
//
//        dropdown.click();
//        dropdown.clear();
//        dropdown.sendKeys(city);
//
//        WebElement option = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//span[text()='" + city + "']")
//                )
//        );
//
//        option.click();
//    }
//
//    public void clickSearchFlights() {
//
//        wait.until(ExpectedConditions.invisibilityOf(pageLoader));
//        try {
//            WebElement overlay = driver.findElement(By.className("datepicker-overlay"));
//            overlay.click();
//        } catch (Exception e) {
//            // overlay not present, continue
//        }
//       
//        WebElement button = wait.until(
//                ExpectedConditions.elementToBeClickable(searchFlightsBtn)
//        );
//
//        button.click();
//    }
//    public void selectFirstFlight() {
//
//        // wait for loader to disappear
//        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("page-loader")));
//        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        // wait for flight result card to appear
//        WebElement bookBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("(//button[contains(@class,'btn') and .//span[contains(text(),'Book')]])[1]")
//                )
//        );
//
//        bookBtn.click();
//    }
//    public void clickBookingForSomeoneElse() {
//
//        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("page-loader")));
//
//        WebElement checkbox = wait.until(
//                ExpectedConditions.visibilityOf(bookingForSomeoneElseCheckbox)
//        );
//
//        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
//    }
//    public WebElement getTitleDropdown() {
//        return titleDropdown;
//    }
//
//    public WebElement getFirstName() {
//        return firstName;
//    }
//
//    public WebElement getLastName() {
//        return lastName;
//    }
//    public WebElement getNationalityDropdown() {
//        return nationalityDropdown;
//    }
//
//    public WebElement getBirthDay() {
//        return birthDay;
//    }
//
//    public WebElement getBirthMonth() {
//        return birthMonth;
//    }
//
//    public WebElement getBirthYear() {
//        return birthYear;
//    }
//
//    public WebElement getPassportNumber() {
//        return passportNumber;
//    }
//    public void acceptTerms() {
//
//        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("page-loader")));
//
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].click();", termsCheckbox);
//    }
//
//    public void clickConfirmBooking() {
//
//        wait.until(ExpectedConditions.elementToBeClickable(confirmBookingBtn));
//
//        confirmBookingBtn.click();
//        wait.until(ExpectedConditions.urlContains("invoice"));
//    }
//    public void acceptTermsIfNotChecked() {
//        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("page-loader")));
//
//        if (!termsCheckbox.isSelected()) {
//            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", termsCheckbox);
//        }
//    }
//
//
//
//	
//}


package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.SeleniumUtils;

public class FlightsPage {

    WebDriver driver;
    WebDriverWait wait;
   SeleniumUtils su;
    public FlightsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        su = new SeleniumUtils(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(xpath="//img[@src='https://phptravels.net/uploads/global/logo.png']")
    WebElement flex;

    @FindBy(xpath="//span[text()='Services']")
    WebElement servicesMenu;

    @FindBy(xpath="//a[contains(@href,'/flights')]")
    WebElement flightsBooking;

    @FindBy(id="page-loader")
    WebElement pageLoader;

    @FindBy(xpath="//input[@placeholder='Departure City or Airport']")
    WebElement fromCity;

    @FindBy(xpath="//input[@placeholder='Arrival City or Airport']")
    WebElement toCity;

    @FindBy(xpath="//button[@type='submit' and contains(@class,'btn')]")
    WebElement searchFlightsBtn;

    @FindBy(xpath="(//button[.//span[text()='Book Now']])[1]")
    WebElement firstBookNowButton;

    @FindBy(xpath="//label[@for='booking_for_someone_else']")
    WebElement bookingForSomeoneElseCheckbox;

    @FindBy(xpath="(//select[contains(@class,'select')])[1]")
    WebElement titleDropdown;

    @FindBy(xpath="//input[contains(@x-model,'first_name')]")
    WebElement firstName;

    @FindBy(xpath="//input[contains(@x-model,'last_name')]")
    WebElement lastName;

    @FindBy(xpath="//select[contains(@x-model,'nationality')]")
    WebElement nationalityDropdown;

    @FindBy(xpath="//select[contains(@x-model,'birth_day')]")
    WebElement birthDay;

    @FindBy(xpath="//select[contains(@x-model,'birth_month')]")
    WebElement birthMonth;

    @FindBy(xpath="//select[contains(@x-model,'birth_year')]")
    WebElement birthYear;

    @FindBy(xpath="//input[contains(@x-model,'passport')]")
    WebElement passportNumber;

    @FindBy(id="terms_accepted")
    WebElement termsCheckbox;

    @FindBy(xpath="//button[contains(@class,'btn') and contains(.,'Confirm Booking')]")
    WebElement confirmBookingBtn;

    // COMMON WAIT METHOD
    public void waitForLoader() {
        try {
            wait.until(ExpectedConditions.invisibilityOf(pageLoader));
        } catch (Exception e) {
            // loader may disappear quickly
        }
    }

    public void flexbtn() {
        waitForLoader();
        su.click( flex);
    }

    public void clickFlightsService() {

        waitForLoader();

        Actions actions = new Actions(driver);

        wait.until(ExpectedConditions.visibilityOf(servicesMenu));

        actions.moveToElement(servicesMenu).perform();

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(flightsBooking));
        su.click(btn);
    }

    public void enterDepartureCity(String city) {

        waitForLoader();

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(fromCity));

        dropdown.click();
        dropdown.clear();
        dropdown.sendKeys(city);

        WebElement option = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[text()='" + city + "']")));

        option.click();
    }

    public void enterArrivalCity(String city) {

        waitForLoader();

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(toCity));

        dropdown.click();
        dropdown.clear();
        dropdown.sendKeys(city);

        WebElement option = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[text()='" + city + "']")));

        option.click();
    }

    public void clickSearchFlights() {

        waitForLoader();

        try {
            WebElement overlay = driver.findElement(By.className("datepicker-overlay"));
            overlay.click();
        } catch (Exception e) {
        }

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(searchFlightsBtn));

        su.click(button);
    }

    public void selectFirstFlight() {

        waitForLoader();

        WebElement bookBtn = wait.until(
                ExpectedConditions.elementToBeClickable(firstBookNowButton));

        su.click(bookBtn);
    }

    public void clickBookingForSomeoneElse() {

        waitForLoader();

        WebElement checkbox = wait.until(
                ExpectedConditions.visibilityOf(bookingForSomeoneElseCheckbox));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);
    }

    public WebElement getTitleDropdown() {
        return titleDropdown;
    }

    public WebElement getFirstName() {
        waitForLoader();
        return firstName;
    }

    public WebElement getLastName() {
        waitForLoader();
        return lastName;
    }

    public WebElement getNationalityDropdown() {
        return nationalityDropdown;
    }

    public WebElement getBirthDay() {
        return birthDay;
    }

    public WebElement getBirthMonth() {
        return birthMonth;
    }

    public WebElement getBirthYear() {
        return birthYear;
    }

    public WebElement getPassportNumber() {
        return passportNumber;
    }

    public void acceptTerms() {

        waitForLoader();

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", termsCheckbox);
    }

    public void acceptTermsIfNotChecked() {

        waitForLoader();

        if (!termsCheckbox.isSelected()) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", termsCheckbox);
        }
    }

    public void clickConfirmBooking() {

        waitForLoader();

        wait.until(ExpectedConditions.elementToBeClickable(confirmBookingBtn));

        su.click(confirmBookingBtn);

        wait.until(ExpectedConditions.urlContains("invoice"));
    }
}