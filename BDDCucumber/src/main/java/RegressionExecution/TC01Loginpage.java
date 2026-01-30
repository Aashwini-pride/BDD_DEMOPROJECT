package RegressionExecution;

import Allpages.Loginpage;
import Base2.Base2;

public class TC01Loginpage extends Loginpage{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		browserIntilization(Base2.Browser, Base2.URL);
		//Enter_email("test@gmail.com");
		//Enter_password("hh77hh");
		LoginButton_click();
		close_browser();
		
	}

}
