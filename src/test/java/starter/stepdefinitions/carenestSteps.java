package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.annotations.Steps;
import starter.pageobjects.LoginPage;
import starter.pageobjects.RegisterPage;
import starter.pageobjects.HomePage;
import static org.assertj.core.api.Assertions.assertThat;

public class carenestSteps {

    @Steps
    LoginPage loginPage;

    @Steps
    RegisterPage registerPage;

    @Steps
    HomePage homePage;

    // Test data — kept unique per run so the email is always fresh
    private String firstName       = "Anitha";
    private String lastName        = "Test";
    private String uniqueEmail;
    private String password        = "Test1234!";

    @Given("Anitha opens the Carenest login page")
    public void anithaOpensLoginPage() {
        loginPage.openPage();
    }

    @When("she navigates to the Register page")
    public void navigateToRegister() {
        loginPage.clickRegisterLink();
    }

    @And("she fills in her details and creates a new account")
    public void createNewAccount() {
        // Generate a unique email each test run
        uniqueEmail = "anitha+" + System.currentTimeMillis() + "@test.com";

        System.out.println("Creating account with email: " + uniqueEmail);

        registerPage.registerWith(firstName, lastName, uniqueEmail, password, password);
    }

    @Then("she should land on the Homepage with a Welcome message")
    public void verifyHomepageWelcome() {
        homePage.waitForPageToLoad();
        String welcomeText = homePage.getWelcomeText();
        System.out.println("Welcome message found: " + welcomeText);

        assertThat(welcomeText)
            .as("Expected the homepage to greet the user with 'Welcome'")
            .containsIgnoringCase("Welcome");
    }
}