package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login_data {
	
	WebDriver driver=new ChromeDriver();
	
	@Given("Load the Page")
	public void load_the_page() {
	    driver.get("https://practicetestautomation.com/practice-test-login/");
	    driver.manage().window().maximize();
	}

	@And("Provide the username and password")
	public void provide_the_username_and_password() {
	    driver.findElement(By.xpath("//input[@name='username']")).sendKeys("student");
	    driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Password123");
	}

	@When("click the submit button and load the page")
	public void click_the_submit_button_and_load_the_page() {
	    driver.findElement(By.xpath("//button[@class='btn']")).click();
	    System.out.println("Page logged in Successfully");
	}

	@Then("Close the page")
	public void close_the_page() {
	    //driver.quit();
	}

}
