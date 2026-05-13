package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends PageObject {

    private static final By WELCOME_MESSAGE =
        By.xpath("//span[contains(text(),'Welcome')]");

    public void waitForPageToLoad() {
        // Render.com pages can be slow on first load — wait up to 20 seconds
//        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(20));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(WELCOME_MESSAGE));
    	$(WELCOME_MESSAGE).waitUntilVisible();
    }

    public boolean welcomeMessageIsVisible() {
        return $(WELCOME_MESSAGE).isDisplayed();
    }

    public String getWelcomeText() {
        return $(WELCOME_MESSAGE).getText();
    }
}