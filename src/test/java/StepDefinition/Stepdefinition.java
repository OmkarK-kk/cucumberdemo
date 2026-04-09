package StepDefinition;

import io.cucumber.java.en.*;
import junit.framework.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjects.LoginPage;

public class Stepdefinition {

    public WebDriver driver;
    public LoginPage lp;

    @Given("User is on login page")
    public void user_is_on_login_page() {
        driver = new ChromeDriver();
        lp = new LoginPage(driver);
        driver.get("https://admin-demo.nopcommerce.com/login?returnUrl=%2Fadmin%2F");
    }

    @When("user enters email as {string} and password as {string}")
    public void user_enters_email_as_and_password_as(String email, String password) {
        lp.setEmail(email);
        lp.setTxtPassword(password);
    }
    @When("Click on login button")
    public void click_on_login_button() {
        lp.clickOnLogin();
    }
    @Then("page title should be {string}")
    public void page_title_should_be(String title) {
        if(driver.getPageSource().contains("Login was unsuccessful."))
        {
            driver.close();
            Assert.assertTrue(false);
        }
        else {
            Assert.assertEquals(title,driver.getTitle());
        }
    }
    @When("user click on logout link")
    public void user_click_on_logout_link() {
        lp.clickOnLogout();
    }

    @Then("close browser")
    public void close_browser() {
        driver.quit();
    }


}
