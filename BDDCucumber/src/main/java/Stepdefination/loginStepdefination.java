package Stepdefination;


import Allpages.Loginpage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginStepdefination extends Loginpage {


		
		@Given("User is on Login page")
		public static void  UserisonLoginpage()
		{
			browserIntilization(Loginpage.Browser, Loginpage.URL);
		}
		
		@When("User Enter username {string}")
		public static void User_Enter_username(String username)
		{
			Enter_email(username,Loginpage.InputEmail);
		}
		
		@When("^User Enter usernames\"([^\"]*)\"$")
		public static void User_Enter_usernames(String username)
		{
			Enter_email(username,Loginpage.InputEmail);
		}
		
		
		@And("User Enter Password {string}")
		public static void User_Enter_Password(String Password)
		{
			Enter_password(Password, Loginpage.Inputpassword);
		}
		
		@And("^User Enter Passwords\"([^\"]*)\"$")
		public static void User_Enter_Passwords(String Password)
		{
			Enter_password(Password, Loginpage.Inputpassword);
		}
		
		@Then("Click on login button")
		public static void Click_on_login_button()
		{
			LoginButton_click();
		}
		
		

	}


