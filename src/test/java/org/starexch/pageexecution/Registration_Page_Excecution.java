package org.starexch.pageexecution;

import org.sterexch_pageobject.Registration_PageLocator;

public class Registration_Page_Excecution extends Registration_PageLocator {
	Registration_PageLocator registerLocator = new Registration_PageLocator();

	// Registration Join now Button

	public void clicks_Join_Now_button(){
		explicit_Wait(getReg_join_now(), 15);
		click_Element(registerLocator.getReg_join_now());

	}
	//  Enter the existing account details
	public void enters_the_existing_account_details(String username, String email, String password , String phone_Number) {
		explicit_Wait(getReg_userName(), 15);
		sendKeysData(registerLocator.getReg_userName(),username);
		sendKeysData(registerLocator.getReg_email_id(), email);
		sendKeysData(registerLocator.getReg_password(), password);
		sendKeysData(registerLocator.getReg_mobilenumber(), phone_Number);


	}
	public void click_Registration() {
		click_Element(registerLocator.getReg_button());
	}


}   