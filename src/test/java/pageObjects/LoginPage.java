package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver)
    {
        super(driver);
    }

    @FindBy(xpath = "//input[@id='Email']")
    private WebElement txtEmail;

    @FindBy(xpath = "//input[@class='password']")
    private WebElement txtPassword;

    @FindBy(xpath = "//button[@class='button-1 login-button']")
    private WebElement btnLogin;

    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement lnkLogout;

    public void setEmail(String email)
    {
        txtEmail.clear();
        txtEmail.sendKeys(email);
    }

    public void setTxtPassword(String password)
    {
        txtPassword.clear();
        txtPassword.sendKeys(password);
    }

    public void clickOnLogin()
    {
        btnLogin.click();
    }

    public void clickOnLogout()
    {
        lnkLogout.click();
    }
}
