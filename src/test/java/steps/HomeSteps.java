package steps;

import org.testng.Assert;

import Baseclass.Libararyclass;
import Pages.Homepage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomeSteps {

    private Homepage home;

    @Given("the user is on the ShopKart home page")
    public void userIsOnHomePage() {
        home = new Homepage(Libararyclass.driver);
        home.open();
    }


    @Then("the page title should contain {string}")
    public void titleShouldContain(String expected) {
        Assert.assertTrue(home.getTitle().contains(expected));
    }

    @Then("the hero heading should be {string}")
    public void heroHeadingShouldBe(String expected) {
        Assert.assertEquals(home.getHeadingText(), expected);
    }

    @Then("the {string} link should be displayed")
    public void navLinkDisplayed(String link) {
        Assert.assertTrue(home.isNavLinkDisplayed(link));
    }

    @When("the user clicks the {string} link")
    public void userClicksNavLink(String link) {
        home.clickNavLink(link);
    }

    @Then("the URL should contain {string}")
    public void urlShouldContain(String part) {
        Assert.assertTrue(Hooks.driver.getCurrentUrl().contains(part));
    }

    @When("the user sorts products by {string}")
    public void userSortsBy(String option) {
        home.sortBy(option);
    }

    @Then("at least one product should be displayed")
    public void productsDisplayed() {
        Assert.assertTrue(home.getProductCount() > 0);
    }
}