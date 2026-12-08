import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ServicesPage;

public class ServicesTest extends BaseTest {

    @Test
    public void addServiceTest() {
        driver.get("https://admin.mazenyasser.me");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("admin@admin.com", "password");
        ServicesPage servicesPage = new ServicesPage(driver);
        servicesPage.addService("Test Service", "Created by automation");
    }
}