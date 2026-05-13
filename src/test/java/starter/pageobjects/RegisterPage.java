package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class RegisterPage extends PageObject {

    private static final String URL = "https://carenest-web-server.onrender.com/register";

    private static final By FIRST_NAME_FIELD       = By.name("firstName");
    private static final By LAST_NAME_FIELD        = By.name("lastName");
    private static final By EMAIL_FIELD            = By.name("email");
    private static final By PASSWORD_FIELD         = By.name("password");
    private static final By CONFIRM_PASSWORD_FIELD = By.name("confirmPassword");

    private static final By CREATE_ACCOUNT_BUTTON =
        By.xpath("//*[contains(translate(., 'CREATE', 'create'), 'create account')]" +
                 "[self::button or self::div or self::a]");

    public void openPage() {                           // ← renamed from open()
        getDriver().get(URL);
    }

    public void registerWith(String firstName,
                              String lastName,
                              String email,
                              String password,
                              String confirmPassword) {
        $(FIRST_NAME_FIELD).type(firstName);
        $(LAST_NAME_FIELD).type(lastName);
        $(EMAIL_FIELD).type(email);
        $(PASSWORD_FIELD).type(password);
        $(CONFIRM_PASSWORD_FIELD).type(confirmPassword);
        $(CREATE_ACCOUNT_BUTTON).click();
    }
}