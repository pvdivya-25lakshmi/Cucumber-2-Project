package com.laptopPurchase;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LaptopPurchaseStep {
	static WebDriver driver;
	static List<String> asList;
	static int i;
	@Given("User launch the browser")
	public void user_launch_the_browser() {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\Divyalakshmi\\Downloads\\msedgedriver.exe");
		driver = new EdgeDriver();
		driver.manage().window().maximize();
	}

	@And("Login to flipkart page")
	public void login_to_flipkart_page() {
			driver.get("https://www.flipkart.com/");
		}

	@When("User search the product")
	public void user_search_the_product() {
		WebElement search =driver.findElement(By.name("q"));
		search.sendKeys("HP victus");
		search.sendKeys(Keys.ENTER);
		driver.findElement(By.xpath("//div[contains(text(),\"HP Victus\")][1]")).click();
	}

	@Then("User handling the window")
	public void user_handling_the_window() {
		String Pwin = driver.getWindowHandle();
		Set<String> allwin =driver.getWindowHandles();

		for(String x: allwin) {
			if (!x.equals(Pwin)) {
				driver.switchTo().window(x);
			}
		}
		
		driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
	}
	
	@When("User search the product with list")
	public void user_search_the_product_with_list(DataTable dataTable) {
		 asList = dataTable.asList();
		for (int i = 0; i<asList.size();i++) {
			WebElement search =driver.findElement(By.name("q"));
			search.sendKeys(asList.get(i));
			search.sendKeys(Keys.ENTER);
			driver.findElement(By.xpath("///div[contains(text(),'" + asList.get(i) + "')][1]")).click();
			
		}
	}
	

}
