package steps;

import io.cucumber.java.en.*;

public class Loginsteps {

    @Given("user is on ShopKart login page")
    public void user_is_on_shop_kart_login_page() {
        // driver.get(".../login.html")
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) { }

    @When("user enters password {string}")
    public void user_enters_password(String password) { }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() { }

    @Then("user should navigate to dashboard")
    public void user_should_navigate_to_dashboard() { }
}