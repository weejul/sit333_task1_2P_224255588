package sit707_week1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * SeleniumOperations - Selenium API operations for SIT333 Week 1 Pass Task.
 */
public class SeleniumOperations {

	/**
	 * Helper to pause execution for a given number of seconds.
	 */
	public static void sleep(int seconds) {
		try {
			Thread.sleep(seconds * 1000L);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Case 1: Open chrome browser, wait, then close.
	 */
	public static void open_chrome_and_close() {
		System.setProperty("webdriver.chrome.driver",
				"/opt/homebrew/bin/chromedriver");
		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);
		sleep(2);
		driver.close();
	}

	/**
	 * Case 2: Open chrome browser, maximize, wait, then close.
	 */
	public static void open_chrome_maximize_close() {
		System.setProperty("webdriver.chrome.driver",
				"/opt/homebrew/bin/chromedriver");
		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);
		driver.manage().window().maximize();
		sleep(2);
		driver.close();
	}

	/**
	 * Case 3: Open chrome browser, load a web page, then close.
	 */
	public static void load_web_page_close() {
		System.setProperty("webdriver.chrome.driver",
				"/opt/homebrew/bin/chromedriver");
		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);
		driver.get("https://www.google.com");
		sleep(2);
		driver.close();
	}

	/**
	 * Case 4: Open chrome, load google.com, resize to 640x480, resize to
	 * 1280x960, then close.
	 */
	public static void open_chrome_loadpage_resize_close() {
		// Fill your personal information.
		System.out.println("Hello from 224255588, VIJUL");

		// Step 1: Locate chrome driver folder in the local drive.
		System.setProperty("webdriver.chrome.driver",
				"/opt/homebrew/bin/chromedriver");

		// Step 2: Use above chrome driver to open up a chromium browser.
		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);
		sleep(2);

		/*
		 * Load google page.
		 */
		System.out.println("Load google.com");
		driver.get("https://www.google.com");
		sleep(2);

		/*
		 * Set window size manually to 640x480 and wait 2 second.
		 * Hint: Explore Selenium window functions to select one which allows to
		 * pass window size in WxH.
		 */
		System.out.println("Resize window to 640x480");
		driver.manage().window().setSize(new Dimension(640, 480));
		sleep(30);

		/*
		 * Double window size manually to 1280x960 and wait 2 second.
		 */
		System.out.println("Resize window to 1280x960");
		driver.manage().window().setSize(new Dimension(1280, 960));
		sleep(30);

		// Sleep a while
		sleep(2);

		// close chrome driver
		driver.close();
	}
}
