package Allpages;


import org.openqa.selenium.By;

import Genericmethod3.Genericmethod3;

public class Loginpage extends Genericmethod3 {
	
	public static By InputEmail = By.name("txtUserName");
	public static By Inputpassword = By.id("txtPassword");
	public static By LoginButton = By.xpath("//input[@value = 'Login']");
	
	public static void Enter_email(String Email, By InputEmail)
	{
		driver.findElement(InputEmail).sendKeys(Email);
	}
	
	public static void Enter_password(String Password, By Inputpassword)
	{
		driver.findElement(Inputpassword).sendKeys(Password);
	}
	
	public static void LoginButton_click()
	{
	driver.findElement(LoginButton).click();
		
	}
	
	public static void close_browser()
	{
		driver.close();
	}

}
