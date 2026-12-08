import org.testng.annotations.Test;
import pages.CyclesPage;
import pages.LoginPage;

public class AdminTest extends BaseTest {

    @Test
    public void openAdminSite() {
        driver.get("https://admin.mazenyasser.me");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("admin@admin.com", "password");
        CyclesPage cyclesPage = new CyclesPage(driver);
        cyclesPage.addCycle("Test Cycle", "90", "Created by automation");
    }
}