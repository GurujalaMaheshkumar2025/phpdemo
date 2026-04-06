////package stepdefinations;
////
////import java.time.Duration;
////
////import org.openqa.selenium.JavascriptExecutor;
////import org.openqa.selenium.WebDriver;
////import org.openqa.selenium.WebElement;
////import org.openqa.selenium.WindowType;
////import org.openqa.selenium.chrome.ChromeDriver;
////import org.openqa.selenium.support.ui.Select;
////
////import io.cucumber.java.en.*;
////
////import pages.DashBoard;
////import pages.FlightsPage;
////import pages.LoginPage;
////import pages.VisaPage;
////import utils.ConfigProperties;
////
////public class PhpOper {
////
////    WebDriver driver;
////
////    ConfigProperties cp;
////    LoginPage pg;
////    DashBoard db;
////    VisaPage vp;
////    FlightsPage fp;
////
////    // Launch Browser
////    @Given("User launches the browser")
////    public void user_launches_the_browser() {
////
////        cp = new ConfigProperties();
////
////        if (cp.getBrowserName().equalsIgnoreCase("chrome")) {
////            driver = new ChromeDriver();
////        }
////    }
////
////    // Open Website
////    @Given("User navigates to PHPTravel")
////    public void user_navigates_to_php_travel() {
////
////        driver.get(cp.getAppUrl());
////        driver.manage().window().maximize();
////        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
////    }
////
////    // Login
////    @When("User logs in with email and password")
////    public void user_logs_in_with_email_and_password() {
////
////        pg = new LoginPage(driver);
////        pg.login();
////    }
////
////    // Visa Service
////    @When("User selects visa service")
////    public void user_selects_visa_service() {
////
////        db = new DashBoard(driver);
////
////        db.clickflex();
////        db.clickservices();
////        db.clickviva();
////    }
////
////    // Visa Booking
////    @Then("User should be redirected to HomePage")
////    public void user_should_be_redirected_to_home_page() throws InterruptedException {
////
////        vp = new VisaPage(driver);
////
////        vp.selectFromCountry("United States");
////        vp.selectToCountry("Australia");
////
////        vp.clicktouristvisa("Business Visa");
////        vp.clickspeed("Express");
////
////        vp.clickOnSearchVisa();
////
////        vp.alldetails();
////
////        vp.fillexpiredate("2", "1", "2034");
////        vp.filldob("20", "11", "2004");
////
////        vp.doscroll();
////    }
////
////    // Close Window
////    @Then("User closes current window")
////    public void user_closes_current_window() {
////
////        driver.close();
////    }
////
////    // Open New Window
////    @When("User opens new window")
////    public void user_opens_new_window() {
////
////        driver.switchTo().newWindow(WindowType.WINDOW);
////    }
////
////    // Select Flights Service
////    @When("User selects flights service")
////    public void user_selects_flights_service() {
////
////        fp = new FlightsPage(driver);
////
////        fp.waitForLoader();
////
////        fp.flexbtn();
////
////        fp.waitForLoader();
////
////        fp.clickFlightsService();
////    }
////
////    // Book Flight
////    @When("User books a flight")
////    public void user_books_a_flight() {
////
////
////        fp.waitForLoader();
////
////        fp.enterDepartureCity("DXB");
////
////        fp.waitForLoader();
////
////        fp.enterArrivalCity("HYD");
////
////        fp.waitForLoader();
////
////        fp.clickSearchFlights();
////
////        fp.waitForLoader();
////
////        fp.selectFirstFlight();
////
////        fp.waitForLoader();
////
////        fp.clickBookingForSomeoneElse();
////
////        // WAIT UNTIL FIRST NAME FIELD IS CLICKABLE
//////        WebElement first = fp.getFirstName();
//////
//////        ((JavascriptExecutor) driver)
//////                .executeScript("arguments[0].scrollIntoView(true);", first);
//////
//////        first.click();
//////        first.clear();
//////        first.sendKeys("Sri");
//////
//////        WebElement last = fp.getLastName();
//////
//////        last.clear();
//////        last.sendKeys("Nidhi");
//////
//////        Select title = new Select(fp.getTitleDropdown());
//////        title.selectByVisibleText("Ms");
////
////        Select nationality = new Select(fp.getNationalityDropdown());
////        nationality.selectByVisibleText("India");
////
////        WebElement passport = fp.getPassportNumber();
////
////        ((JavascriptExecutor) driver)
////                .executeScript("arguments[0].scrollIntoView(true);", passport);
////
////        passport.clear();
////        passport.sendKeys("1234567");
////    }
//////        fp.waitForLoader();
//////
//////        fp.enterDepartureCity("DXB");
//////
//////        fp.waitForLoader();
//////
//////        fp.enterArrivalCity("HYD");
//////
//////        fp.waitForLoader();
//////
//////        fp.clickSearchFlights();
//////
//////        fp.waitForLoader();
//////
//////        fp.selectFirstFlight();
//////
//////        fp.waitForLoader();
//////
//////        fp.clickBookingForSomeoneElse();
//////     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//////        Select title = new Select(fp.getTitleDropdown());
//////        title.selectByVisibleText("Ms");
//////
//////        fp.waitForLoader();
//////
//////        fp.getFirstName().clear();
//////        fp.getFirstName().sendKeys("Sri");
//////
//////        fp.getLastName().clear();
//////        fp.getLastName().sendKeys("Nidhi");
//////
//////        Select nationality = new Select(fp.getNationalityDropdown());
//////        nationality.selectByVisibleText("India");
//////
//////        WebElement passport = fp.getPassportNumber();
//////
//////        ((JavascriptExecutor) driver)
//////                .executeScript("arguments[0].scrollIntoView(true);", passport);
//////
//////        passport.clear();
//////        passport.sendKeys("1234567");
//////    }
////
////    // Confirm Booking
////    @Then("User verifies dashboard is displayed")
////    public void user_verifies_dashboard_is_displayed() {
////
////        fp.waitForLoader();
////
////        fp.acceptTerms();
////
////        fp.waitForLoader();
////
////        fp.clickConfirmBooking();
////    }
////}
//
package stepdefinations;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashBoard;
import pages.FlightsPage;
import pages.LoginPage;
import pages.VisaPage;
import utils.ConfigProperties;

public class PhpOper {

    WebDriver driver;
    WebDriverWait wait;
    ConfigProperties cp;
    LoginPage pg;
    DashBoard db;
    VisaPage vp;
    FlightsPage fp;

    // Launch Browser
    @Given("User launches the browser")
    public void user_launches_the_browser() {

        cp = new ConfigProperties();

        if (cp.getBrowserName().equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Open Website
    @Given("User navigates to PHPTravel")
    public void user_navigates_to_php_travel() {

        driver.get(cp.getAppUrl());
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // Login
    @When("User logs in with email and password")
    public void user_logs_in_with_email_and_password() {

        pg = new LoginPage(driver);
        pg.login();
    }

    // Visa Service
    @When("User selects visa service")
    public void user_selects_visa_service() {

        db = new DashBoard(driver);

        db.clickflex();
        db.clickservices();
        db.clickviva();
    }

    // Visa Booking
    @Then("User should be redirected to HomePage")
    public void user_should_be_redirected_to_home_page() throws InterruptedException {

        vp = new VisaPage(driver);

        vp.selectFromCountry("United States");
        vp.selectToCountry("Australia");

        vp.clicktouristvisa("Business Visa");
        vp.clickspeed("Express");

        vp.clickOnSearchVisa();

        vp.alldetails();

        vp.fillexpiredate("2", "1", "2034");
        vp.filldob("20", "11", "2004");

        vp.doscroll();
    }

    // Close Window
    @Then("User closes current window")
    public void user_closes_current_window() {

        driver.close();
    }

    // Open New Window
    @When("User opens new window")
    public void user_opens_new_window() {

        driver.switchTo().newWindow(WindowType.WINDOW);
    }

    // Select Flights Service
    @When("User selects flights service")
    public void user_selects_flights_service() {

        fp = new FlightsPage(driver);

        fp.waitForLoader();

        fp.flexbtn();

        fp.waitForLoader();

        fp.clickFlightsService();
    }

    // Book Flight
    @When("User books a flight")
    public void user_books_a_flight() {

    	fp.waitForLoader();

    	fp.enterDepartureCity("DXB");

    	fp.waitForLoader();

    	fp.enterArrivalCity("HYD");

    	fp.waitForLoader();

    	fp.clickSearchFlights();

    	fp.waitForLoader();

    	fp.selectFirstFlight();

    	fp.waitForLoader();

    	/* HANDLE EXTRA TAB */
    	String mainWindow = driver.getWindowHandle();

    	for (String window : driver.getWindowHandles()) {

    	    if (!window.equals(mainWindow)) {

    	        driver.switchTo().window(window);

    	        if (!driver.getCurrentUrl().contains("phptravels")) {
    	            driver.close();
    	        }
    	    }
    	}

    	driver.switchTo().window(mainWindow);

    	/* CONTINUE */

    	fp.clickBookingForSomeoneElse();



    	WebElement titleDrop = fp.getTitleDropdown();

    	wait.until(driver -> titleDrop.isEnabled());

    	Select title = new Select(titleDrop);
    	title.selectByVisibleText("Ms");

    	fp.waitForLoader();

    	WebElement first = fp.getFirstName();

    	wait.until(ExpectedConditions.elementToBeClickable(first));

    	((JavascriptExecutor) driver)
    	.executeScript("arguments[0].scrollIntoView(true);", first);

    	first.clear();
    	first.sendKeys("Sri");

    	WebElement last = fp.getLastName();

    	wait.until(ExpectedConditions.elementToBeClickable(last));

    	last.clear();
    	last.sendKeys("Nidhi");

    	Select nationality = new Select(fp.getNationalityDropdown());
    	nationality.selectByVisibleText("India");

    	WebElement passport = fp.getPassportNumber();

    	((JavascriptExecutor) driver)
    	.executeScript("arguments[0].scrollIntoView(true);", passport);

    	wait.until(ExpectedConditions.elementToBeClickable(passport));

    	passport.clear();
    	passport.sendKeys("1234567");
    }

    // Confirm Booking
    @Then("User verifies dashboard is displayed")
    public void user_verifies_dashboard_is_displayed() {

        fp.waitForLoader();

        fp.acceptTerms();

        fp.waitForLoader();

        fp.clickConfirmBooking();
    }
}
