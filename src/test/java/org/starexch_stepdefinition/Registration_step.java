package org.starexch_stepdefinition;

import org.starexch.pageexecution.Registration_Page_Excecution;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Registration_step extends Registration_Page_Excecution {

 
	@Given("User is on the Funmatch Page")
	public void user_is_on_the_funmatch_page() {

	}

	@When("User clicks the Join now button")
	public void user_clicks_the_join_now_button() {
		clicks_Join_Now_button();
	}

	@When("User enters the Existing Account details {string},{string},{string},{string}")
	public void user_enters_the_existing_account_details(String username, String email, String password,
			String phoneNumber) {
		enters_the_existing_account_details(username, email, password, phoneNumber);

	}

	@When("User clicks the Register button")
	public void user_clicks_the_register_button() {
		click_Registration();
	}

	@Then("User should see the Funmatch Home Page {string}")
	public void user_should_see_the_funmatch_home_page(String expected_value) {
		//reg_error_Message(expected_value);

	}

//  Scenario 2

	@When("User clicks the Resgister button Without any Credentials entered")
	public void user_clicks_the_resgister_button_without_any_credentials_entered() {
		click_Registration();

	}

//  Scenario 3

	@When("User enters the invalid email Account {string},{string},{string},{string}")
	public void user_enters_the_invalid_email_account(String username, String email, String password,
			String phoneNumber) {

		enters_the_existing_account_details(username, email, password, phoneNumber);

	}

	@When("User clicks the Register button with invalid email")
	public void user_clicks_the_register_button_with_invalid_email() {

		click_Registration();

	}

	@Then("User should see the error message of invalid email {string}")
	public void user_should_see_the_error_message_of_invalid_email(String expected_value) {

		//reg_error_Message(expected_value);

	}

// scenario 4

	@When("User enters the invalid phone number {string},{string},{string},{string}")
	public void user_enters_the_invalid_phone_number(String username, String email, String password,
			String phoneNumber) {
		enters_the_existing_account_details(username, email, password, phoneNumber);

	}

	@When("User clicks the Register button with invalid phone number")
	public void user_clicks_the_register_button_with_invalid_phone_number() {
		click_Registration();

	}

	@Then("User should see the error message of invalid phone number {string}")
	public void user_should_see_the_error_message_of_invalid_phone_number(String expected_value) {

		//reg_error_Message(expected_value);
	}

}

