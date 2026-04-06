package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.SeleniumUtils;

public class VisaPage {

    WebDriver driver;
    WebDriverWait wait;
  Actions ac;
  SeleniumUtils su;
  JavascriptExecutor js;
    public VisaPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
        ac=new Actions(driver);
        su = new SeleniumUtils(driver);
        js=(JavascriptExecutor) driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @FindBy(xpath = "//span[normalize-space()='Visa Booking']")
    WebElement visabooking;

    @FindBy(xpath = "//span[normalize-space()='Tourist Visa']")
    WebElement visatype;
    @FindBy(xpath="//label[text()='First Name']/following::input[@type='text']")
    WebElement firstname;
    @FindBy(xpath="//label[text()='Last Name']/following::input[@type='text']")
    WebElement lname;
    @FindBy(xpath="//input[@placeholder='Enter Passport Number']") WebElement passn;
    By loader = By.id("page-loader");
    @FindBy(xpath="//input[@id='terms_accepted']")WebElement checkbox1;
    @FindBy(xpath="//span[text()='Submit Application']")WebElement submit;
    
    
    
    public void selectFromCountry(String country) throws InterruptedException {

        Thread.sleep(3000);

        WebElement dropdown = driver.findElements(

                By.xpath("//div[contains(@class,'input cursor-pointer')]")

        ).get(0);

        dropdown.click();

        // [1] = first search box (From Country)

        WebElement searchBox = wait.until(

                ExpectedConditions.visibilityOfElementLocated(

                        By.xpath("(//input[@placeholder='Search...'])[1]")

                )

        );

        searchBox.sendKeys(country);



        WebElement option = wait.until(

                ExpectedConditions.elementToBeClickable(

                        By.xpath("(//div[contains(@class,'input-dropdown-item') and contains(.,'" + country + "')])[1]")

                )

        );

        option.click();

        searchBox.sendKeys(Keys.ESCAPE);

    }

    public void selectToCountry(String country) throws InterruptedException {

        Thread.sleep(2000);

        // Step 1: Click To Country dropdown (second one)

        List<WebElement> dropdowns = driver.findElements(

                By.xpath("//div[contains(@class,'input cursor-pointer')]")

        );

        dropdowns.get(1).click();



        Thread.sleep(1000);

        // Step 2: [last()] = second/active search box (To Country)

        WebElement searchBox = wait.until(

                ExpectedConditions.visibilityOfElementLocated(

                        By.xpath("(//input[@placeholder='Search...'])[last()]")

                )

        );

        searchBox.clear();

        searchBox.sendKeys(country);

        Thread.sleep(800);

        // Step 3: SAME class as From Country + [last()] to target To Country list

        WebElement option = wait.until(

                ExpectedConditions.elementToBeClickable(

                        By.xpath("(//div[contains(@class,'input-dropdown-item') and contains(.,'" + country + "')])[last()]")

                )

        );

        option.click();



        Thread.sleep(500);

    }

    

    public void waitForLoader() {

        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
    }

    public void clicktouristvisa(String visa) {

        waitForLoader();

        wait.until(ExpectedConditions.elementToBeClickable(visatype));
        su.click(visatype);

        By option = By.xpath("//span[normalize-space()='" + visa + "']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(option));
        WebElement op=wait.until(ExpectedConditions.elementToBeClickable(option));
        su.click(op);
    }

    public void clickspeed(String speed) {

        waitForLoader();

        By dropdown = By.xpath("//span[normalize-space()='Standard']/ancestor::div[contains(@class,'cursor-pointer')]");

        wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

        By option = By.xpath("//*[normalize-space()='" + speed + "']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(option));
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
    }
    @FindBy(xpath ="//span[text()='Check Visa']")WebElement CheckVisa;

    public void clickOnSearchVisa() {

    	su.click(CheckVisa);

    }
    
//   Select sc;
   
   @FindBy(xpath="//Select[@x-model='traveler.expiry_day']")WebElement day;
   @FindBy(xpath="//Select[@x-model='traveler.expiry_month']")WebElement mon;
   @FindBy(xpath="//Select[@x-model='traveler.expiry_year']")WebElement year;
   public void fillexpiredate(String dy,String mn,String yr)
   {
	  
	   
	   String pday=String.format("%02d", Integer.parseInt(dy));
	   String pmon=String.format("%02d", Integer.parseInt(mn));
	 
	   new Select(wait.until(ExpectedConditions.visibilityOf(day))).selectByValue(pday);
	   new Select(wait.until(ExpectedConditions.visibilityOf(mon))).selectByValue(pmon);
	   new Select(wait.until(ExpectedConditions.visibilityOf(year))).selectByVisibleText(yr);
   }
   
   @FindBy(xpath="//Select[@x-model='traveler.dob_day']")WebElement day1;
   @FindBy(xpath="//Select[@x-model='traveler.dob_month']")WebElement mon1;
   @FindBy(xpath="//Select[@x-model='traveler.dob_year']")WebElement year1;
   public void filldob(String dy,String mn,String yr)
   {
	  
	   
	   String pday=String.format("%02d", Integer.parseInt(dy));
	   String pmon=String.format("%02d", Integer.parseInt(mn));
	 
	   new Select(wait.until(ExpectedConditions.visibilityOf(day1))).selectByValue(pday);
	   new Select(wait.until(ExpectedConditions.visibilityOf(mon1))).selectByValue(pmon);
	   new Select(wait.until(ExpectedConditions.visibilityOf(year1))).selectByVisibleText(yr);
   }
   
   
    public void alldetails()
    {
//    	firstname.sendKeys("Mahesh");
//    	lname.sendKeys("kumar");
    	passn.sendKeys("123456");
    }
    public void doscroll() 
    {
//    	ac.sendKeys(Keys.PAGE_DOWN);
//    	
//    	Thread.sleep(2000);
//      checkbox.click();
//      submit.click();
//    	js.executeScript("arguments[0].scrollIntoView(true);", checkbox);
//
//        wait.until(ExpectedConditions.elementToBeClickable(checkbox));
//        checkbox.click();
//
//        wait.until(ExpectedConditions.elementToBeClickable(submit));
//        submit.click();
    	
//    	js.executeScript("arguments[0].scrollIntoView(true);", checkbox);
//
//        wait.until(ExpectedConditions.visibilityOf(checkbox));
//        wait.until(ExpectedConditions.elementToBeClickable(checkbox));
//        checkbox.click();
//
//        wait.until(ExpectedConditions.elementToBeClickable(submit));
//        submit.click();
    	WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(checkbox1));
//		actions.sendKeys(Keys.PAGE_DOWN).perform();
//		checkbox.click();
		js.executeScript("arguments[0].scrollIntoView(true);", checkbox);
		js.executeScript("arguments[0].click();", checkbox);
		su.click(submit);
    	 
    }
}