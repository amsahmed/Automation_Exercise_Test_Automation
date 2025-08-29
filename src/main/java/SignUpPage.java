import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class SignUpPage {

    private WebDriver driver;

    //Constructor
    public SignUpPage (WebDriver driver) {this.driver=driver;}
    private WebDriverWait wait;
    Duration waitTime = Duration.ofSeconds(30);

    //Locators
    private By nameFaild = By.xpath("//input[@data-qa=\"signup-name\"]");
    private By emailFaild = By.xpath("//input[@data-qa=\"signup-email\"]");
    private By signUpButton =By.xpath("//button[@data-qa=\"signup-button\"]");
    private By signUpPage =By.xpath("//a[@href=\"/login\"]");
    private By actualSignUpPageText = By.xpath("//b[text()=\"Enter Account Information\"]");

    //User Data in SignUP
    private By passwordFaild = By.xpath("//input[@data-qa=\"password\"]");
    private By firstName =By.xpath("//input[@data-qa=\"first_name\"]");
    private By lastName = By.xpath("//input[@data-qa=\"last_name\"]");
    private By address =By.xpath("//input[@data-qa=\"address\"]");
    private By country =By.xpath("//option[@value=\"United States\"]");
    private By state = By.xpath("//input[@data-qa=\"state\"]");
    private By city =By.xpath("//input[@data-qa=\"city\"]");
    private By zipCode =By.xpath("//input[@data-qa=\"zipcode\"]");
    private By mobileNumber = By.xpath("//input[@data-qa=\"mobile_number\"]");
    private By createAccount =By.xpath("//button[@data-qa=\"create-account\"]");

    //Assertions
    public void navigateToSignUpPage (){
        driver.findElement(signUpPage).click();
    }
    /*public void navigateToSignUpPage2 (){
        driver.navigate().to();
    }*/
    public void enterName (String registerName){
    driver.findElement(nameFaild).clear();
    driver.findElement(nameFaild).sendKeys(registerName);
    }

    public void enterEmail (String registerEmail){
    driver.findElement(emailFaild).clear();
    driver.findElement(emailFaild).sendKeys(registerEmail);
    }

    public void submitSignUp (){
    driver.findElement(signUpButton).click();
    }

    public void actualSignUpPage (String expectedSignUpPage){
        String actualSignUpPage =driver.findElement(actualSignUpPageText).getText();
        Assert.assertEquals(actualSignUpPage,expectedSignUpPage);

    }

    public void enterAccountInformation(String userPassword,
                                        String userfirstName,
                                        String uselastName,
                                        String useraddress,
                                        String userstate,
                                        String usercity,
                                        String userzipCode,
                                        String usermobileNumber){

    driver.findElement(passwordFaild).clear();
    driver.findElement(passwordFaild).sendKeys(userPassword);

    driver.findElement(firstName).clear();
    driver.findElement(firstName).sendKeys(userfirstName);

    driver.findElement(lastName).clear();
    driver.findElement(lastName).sendKeys(uselastName);

    driver.findElement(address).clear();
    driver.findElement(address).sendKeys(useraddress);

    driver.findElement(country).click();

    driver.findElement(state).clear();
    driver.findElement(state).sendKeys(userstate);

    driver.findElement(city).clear();
    driver.findElement(city).sendKeys(usercity);

    driver.findElement(zipCode).clear();
    driver.findElement(zipCode).sendKeys(userzipCode);

    driver.findElement(mobileNumber).clear();
    driver.findElement(mobileNumber).sendKeys(usermobileNumber);

    driver.findElement(createAccount).click();

    }
}
