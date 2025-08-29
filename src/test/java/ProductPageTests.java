import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductPageTests {
    private WebDriver driver;
    private AutomationExerciseHomePage automationExerciseHomePage;
    private BlueTopProductPage blueTopProductPage;
    private CartPage cartPage;
    private SignUpPage signUpPage;
    private String uRL = "https://www.automationexercise.com/";
    private String expectedProductName = "Blue Top";
    private String quantity = "500";
    private String expectedTotalPrice = "250000";
    private String expectedProductPrice = "500";
    private String exepectedColor = "rgb(254, 152, 15) none repeat scroll 0% 0% / auto padding-box border-box";
    //SignUp Information
    private String registerName = "Ahmed";
    private String registerEmail = "ahmedtest999@gmail.com";
    //Account Information
    private String expectedSignUpPage = "ENTER ACCOUNT INFORMATION";
    private String userfirstName = "Ahmed";
    private String uselastName = "Mohamed";
    private String usercountry = "United States";
    private String userPassword ="A589430958";
    private String useraddress = "Giza";
    private String userstate ="giza";
    private String usercity = "giza";
    private String userzipCode = "12113";
    private String usermobileNumber ="01000000000";

    @BeforeMethod
    public void setup (){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        automationExerciseHomePage = new AutomationExerciseHomePage(driver);
        blueTopProductPage = new BlueTopProductPage(driver);
        cartPage =new CartPage(driver);
        signUpPage =new SignUpPage(driver);
        automationExerciseHomePage.navigateToUrl(uRL);
    }

    @Test
    public void validateThatTheUserCanNavigateToProductName (){
        automationExerciseHomePage.clickViewProuductButton();
        blueTopProductPage.nameProductIsDisplayed(expectedProductName);
        blueTopProductPage.assertProductPrice(expectedProductPrice);
        blueTopProductPage.assertColorAddToCart(exepectedColor);
        blueTopProductPage.enterQuantity(quantity);
        blueTopProductPage.clickAddToCart();
        blueTopProductPage.goToViewCart();
        cartPage.assertTotalPrice(expectedTotalPrice);
    }


    @Test
    public void validateThatTheUserCanSignUp (){
        signUpPage.navigateToSignUpPage();
        signUpPage.enterName(registerName);
        signUpPage.enterEmail(registerEmail);
        signUpPage.submitSignUp();
        signUpPage.actualSignUpPage(expectedSignUpPage);
        signUpPage.enterAccountInformation(userPassword,userfirstName,uselastName,useraddress,userstate,usercity,userzipCode,usermobileNumber);
    }

        @AfterMethod
        public void close (){
            driver.close();
        }
}
