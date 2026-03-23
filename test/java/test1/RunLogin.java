package test1;

import org.testng.annotations.Test;

import base1.LaunchWebsite;
import pages1.LoginPage;

public class RunLogin extends LaunchWebsite {
  @Test
  public void run() {
	  LoginPage lp = new LoginPage(dr);
	  lp.enterUserName("Admin");
	  lp.enterPassword("123123");
  }
}
