package org.sterexch_pageobject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.sterexch.utility.Base_Class;

public class Registration_PageLocator extends Base_Class {
	public Registration_PageLocator() {
		PageFactory.initElements(driver, this);
		
	}
	// Registration page Join now element 
	@FindBy(xpath="//a[@id='reg_id']")
	private WebElement reg_join_now; 
	
	@FindBy(xpath="(//input[@class='login_user_inp_nw invalid_brdr resetKey'])[1]")
	private WebElement reg_userName;
	
	@FindBy(xpath ="(//input[@class='login_user_inp_nw invalid_brdr resetKey'])[2]")
	private WebElement reg_email_id;
	
	@FindBy(xpath="//input[@class='login_user_inp_nw invalid_brdr cls_space_res']")
	private WebElement reg_password;
	
	@FindBy(xpath="//input[@class='login_user_inp_nw invalid_brdr mobileNumberValidation resetKey']")
	private WebElement reg_mobilenumber;
	
	@FindBy(xpath="//button[@class='action_btn cls_register_new']")
	private WebElement reg_button;

	public WebElement getReg_join_now() {
		return reg_join_now;
	}

	public WebElement getReg_userName() {
		return reg_userName;
	}

	public WebElement getReg_email_id() {
		return reg_email_id;
	}

	public WebElement getReg_password() {
		return reg_password;
	}

	public WebElement getReg_mobilenumber() {
		return reg_mobilenumber;
	}

	public WebElement getReg_button() {
		return reg_button;
	}
	
}
