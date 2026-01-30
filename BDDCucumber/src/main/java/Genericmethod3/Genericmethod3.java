package Genericmethod3;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import Base2.Base2;

public class Genericmethod3 extends Base2 {
	
	public static void dragAnddrop(WebElement source, WebElement Dest)
	{
		Actions act = new Actions(driver);
		act.dragAndDrop(source, Dest).build().perform();
	}
	
	public static void right_click(WebElement ele)
	{
		Actions act = new Actions(driver);
		act.contextClick(ele).build().perform();
	}
	
	public static void click_javascriptexe(WebElement ele)
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("argument[0].click;", ele);
	}
	
	public static void selectBy_visibletext( WebElement ele, String name)
	{
		Select obj = new Select(ele);
		obj.selectByVisibleText(name);
	}
	
	public static void frame_id(String index)
	{
		driver.switchTo().frame(index)	;
	}
	
	

}
