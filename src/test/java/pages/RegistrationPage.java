package pages;

import abstractComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage extends AbstractComponents {

    private WebDriver driver;

    @FindBy(id = "//button[normalize-space()='Sign In']")
    private WebElement signIn;

    @FindBy(xpath = "//button[@class='chakra-button css-1g5pcsl']")
    private WebElement signUpBtn;

    @FindBy(xpath = "//input[@name='email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordInput;

    @FindBy(xpath = " //button[@type='submit']")
    private WebElement registerBtn;

    @FindBy(xpath = "//div[@id='field-:r10q:-feedback']")
    private  WebElement emailErrorMessage;

    By bysignIn = By.xpath("//button[normalize-space()='Sign In']");
    By bySignUp = By.xpath("//button[@class='chakra-button css-1g5pcsl']");
    By byErrorMessage = By.xpath("//div[@id='field-:r10q:-feedback']");

    public RegistrationPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    public void open(String url){
        driver.get(url);
    }

    public  void  clickSignInBtn(){
        super.waitForElementClickable(bysignIn);
        signIn.click();
    }

    public  void  clickSignUpBtn(){
        super.waitForElementClickable(bySignUp);
        signUpBtn.click();
    }
    public void enterEmail(String email){
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password){
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickRegister(){
        registerBtn.click();
    }

    public String getErrorMessage(){
        try {
            super.waitForElementToAppear(byErrorMessage);
            return emailErrorMessage.getText();
        } catch (Exception e){
            return "";
        }
    }

    public void register(String email, String password){
        enterEmail(email);
        enterPassword(password);
        clickRegister();
    }

}
