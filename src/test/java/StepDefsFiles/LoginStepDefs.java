package StepDefsFiles;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefs 
{
	static WebDriver driver;
	@Given("user is on login page")
	public void user_is_on_login_page() {
	   driver=new ChromeDriver();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
	   driver.findElement(By.name("username")).sendKeys("Admin");
	   driver.findElement(By.name("password")).sendKeys("admin123");	   
	}
	
	@And("user clicks on Login button")
	public void user_clicks_on_Login_button() {
		driver.findElement(By.xpath("//*[@type='submit']")).click();
	}

	@Then("user should be navigated to homepage")
	public void user_should_be_navigated_to_homepage() {
	    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[text()='Dashboard'])[2]")));
	}

	@And("close the browser")
	public void close_the_browser() {
	    driver.close();
	}
}