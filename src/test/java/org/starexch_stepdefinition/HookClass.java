package org.starexch_stepdefinition;


import org.junit.Before;
import org.sterexch.utility.Base_Class;

import io.cucumber.java.After;

public class HookClass extends Base_Class {
	@Before
	public void beforeScenario() throws Exception {
		browserLaunch(readPropertyFile("browsername"));
		enterUrl(readPropertyFile("url"));
		windowMaximize();
	}
	@After
	public void afterScenario() {
		closeBrowser();

	}

}
