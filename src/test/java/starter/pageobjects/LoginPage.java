package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {

    private static final String URL = "https://carenest-web-server.onrender.com/login";
    private static final By REGISTER_LINK = By.linkText("Register here");

    public void openPage() {                           // ← renamed from open()
        getDriver().get(URL);
    }

    public void clickRegisterLink() {
        $(REGISTER_LINK).click();
    }
}