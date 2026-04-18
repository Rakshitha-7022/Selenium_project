package com.usermanagement.testcases;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.usermanagement.base.BaseTest;

public class LoginTest extends BaseTest
{
	@Test
	public void validLogin() 
	{
		loginpg.checkCreateLink();
		boolean checkusnTf=loginpg.checkUsnTf();
		Assert.assertTrue(checkusnTf);
		Reporter.log("checkusnTf Tc is pass",true);
		boolean checkpswTf=loginpg.checkPwdTf();
		Assert.assertTrue(checkpswTf);
		Reporter.log("checkpswTf Tc is pass",true);
		boolean checkLoginBtn=loginpg.checkLoginBtn();
		Assert.assertTrue(checkLoginBtn);
		Reporter.log("checkLoginBtn Tc is pass",true);
	}
}
