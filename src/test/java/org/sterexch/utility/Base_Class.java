package org.sterexch.utility;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.logging.FileHandler;
import java.time.Duration;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Base_Class {
	public static WebDriver driver;

	public static void browserLaunch(String browser) {
		switch (browser.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
			
		case "firefox":
			driver = new FirefoxDriver();
			break;
		
		case "edge":
			driver = new EdgeDriver();
			break;
			
		default:
			System.out.println("This browser is not feasible");
			break;
		}

	}
	public static void enterUrl(String url) {
		driver.get(url);
	}
	
	public String getCurrentUrl() {

		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
		
	}
	
	public static void windowMaximize() {
		driver.manage().window().maximize();
	}
	
	public static String getPageUrl() {
		String textUrl = driver.getCurrentUrl();
		return textUrl;	
	}
	public static void sendKeysData(WebElement element, String data) {
		element.sendKeys(data);
	}
	public static void click_Element(WebElement element) {
		element.click();
	}

	public static WebElement findElementByXpath(String xpath) {
		return driver.findElement(By.xpath(xpath));
	}
	
	public static String pageTitle() {
		String pageTitle = driver.getTitle();
		return pageTitle;
		
	}

	public static void pageClose() {
		driver.close();
	}
	public static void closeBrowser() {
		driver.quit();
	}
	
	public static void dropDownSelectAValue(String value,WebElement element) {
		Select s = new Select(element);
		s.selectByValue(value);
	}
	public static String getText(WebElement element) {
		String data = element.getText();
		return data;
	
	}
	public static void dragAndDrop(WebElement source,WebElement destination) {
		Actions ac = new Actions(driver);
		ac.dragAndDrop(source, destination).perform();
	}
	public static void rightClick(WebElement element) {
		Actions ac = new Actions(driver);
		ac.contextClick(element).perform();
	}
	
	public static void doubleClick(WebElement element) {
		Actions ac = new Actions(driver);
		ac.doubleClick(element).perform();
	}
	
	public static void back() {
		driver.navigate().back();
	}
	
	public static void forward() {
		driver.navigate().forward();
	}
	
	public static void refresh() {
		driver.navigate().refresh();
	}
	
	public static void navigateTo(String element) {
		driver.navigate().to(element);
	}
	
	public static void mouseHover(WebElement element) {
		Actions ac = new Actions(driver);
		ac.moveToElement(element).perform();
	}
	
	public static void simpleAlert() {
		driver.switchTo().alert().accept();
	}
	
	public static void confirmAlert(String option) {
		switch(option) {
		case "accept":
			driver.switchTo().alert().accept();
			break;
		
		case "dismiss":
			driver.switchTo().alert().dismiss();
			break;
		}	
		
	}
	
	public static void promptAlert(String data) {
		Alert element = driver.switchTo().alert();
		element.sendKeys(data);
		element.accept();
	}
	
	public static void frameIndex(int index) {
		driver.switchTo().frame(index);
	}
	
	public static void frameCount() {
		List<WebElement> frameCount = driver.findElements(By.tagName("iframe"));
		int frameList = frameCount.size();
		System.out.println("Number of frame present in the Webpage : "+frameList);
	}

	
	public static void jsSetAttribute(WebElement element, String data) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value', '"+data+"')", element);
	}
	
	public static void jsGetAttribute(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String data = (String) js.executeScript("return arguments[0].getAttribute('value')", element);
		System.out.println(data);
	}
	
	public static void jsClick(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", element);
	}
	
	public static void jsHighLight(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('style','background:blue ;border: solid 10px green;');",element);
	}
	
	public static void scrollUpAndDown(int startVal, int endVal) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy('"+startVal+"','"+endVal+"')");
		
	}
	
	public static void scrollIntoView(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);",element);
	}
	
	public static String getWindowId() {
		String windowId = driver.getWindowHandle();
		return windowId;
	}
	

	public static void getDropDownOptions(WebElement element) {
		Select s = new Select(element);
		List<WebElement> options = s.getOptions();
		for (int i = 0; i < options.size(); i++) {
			System.out.println(options.get(i).getText());
	}
	}
	
	public static void selectByVisibleText(WebElement element,String text) {
		Select s = new Select(element);
		s.selectByVisibleText(text);
	}
	
	public static void selectByIndex(WebElement element,int index) {
		Select s = new Select(element);
		s.selectByIndex(index);
	}
		
	public static void deselectAllOptions(WebElement element) {
		Select s = new Select(element);
		s.deselectAll();
	}
	
	public static void impilicit_Wait(int sec) {
	
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	public static void explicit_Wait(WebElement element, int duration) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(duration));
		wait.until(ExpectedConditions.visibilityOf(element));
		
	}
	
	public static String getProjectPath() {
		String property = System.getProperty("user.dir");
		return property;
		
	}

	
	public static String readPropertyFile(String key) throws Exception {
		FileReader read = new FileReader(getProjectPath()+"\\src\\test\\resources\\Test Data\\config.properties");
		
		Properties prop = new Properties();
		prop.load(read);
		String value = prop.getProperty(key);
		
		return value;
	}

	public static void getWindowIds(int a) {
		Set<String> allIds = driver.getWindowHandles();

		List<String> windowIds = new LinkedList<>(allIds);
		String parent = windowIds.get(a);
		driver.switchTo().window(parent);
	}
	public static void getswitchtowindow(String windows) {
		driver.switchTo().window(windows);
		
	}

	public static void addingListForLoop(int startValue,int endValue,List<String> a,String[] value) {
		for (int i = startValue; i < endValue; i++) {
			a.add(value[i]);
//			System.out.println(a.get(i));
		}
	}
	
	
	public static void sleep(int value) throws InterruptedException {
		Thread.sleep(value);
	}
	
	public static void ForLoop(int iStartValue,int iEndValue,List<String> a,List<WebElement> recommended_Games, WebElement continueToGameButton) throws InterruptedException {
		for (int i = iStartValue; i < iEndValue; i++) {
			sleep(2000);
			scrollIntoView(recommended_Games.get(i));
			sleep(2000);
			jsClick(recommended_Games.get(i));
			click_Element(continueToGameButton);
			getWindowIds(1);
			sleep(2000);
			String actualTitle = driver.getTitle();	
//			System.out.println(actualTitle);
			pageClose();
			sleep(3000);
			getWindowIds(0);
//			System.out.println("Expected title: " + a.get(i));
//			System.out.println("Actual title: " + actualTitle);
			sleep(3000);
			if (a.get(i).equals(actualTitle)) {
//				Assert.assertEquals("Verify the Live casino Games", a.get(i), actualTitle);
//				System.out.println("Step : "+i);
				sleep(3000);
			}
		}
	}
}






