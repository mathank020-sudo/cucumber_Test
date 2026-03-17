package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Test_sd {
	@Given("I am logged in")
	public void i_am_logged_in() {
	    System.out.println("logged in");
	}

	@And("my account has a balance of ${int}")
	public void my_account_has_a_balance_of_$(Integer int1) {
	    System.out.println("Balance should be 100");
	}

	@When("I withdraw ${int}")
	public void i_withdraw_$(Integer int1) {
	    System.out.println("withdraw 30");
	}

	@Then("my account balance should be ${int}")
	public void my_account_balance_should_be_$(Integer int1) {
	    System.out.println("Balance should be 70");
	}

}
