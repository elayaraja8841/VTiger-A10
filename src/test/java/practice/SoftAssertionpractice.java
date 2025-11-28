package practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionpractice {
	@Test(priority = 1)
	public void strictLevelAssertion()
	{
		String expectedValue="Selenium";
		String actualValue="Selensium";
		System.out.println("Strict level soft assertion starts");
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualValue, expectedValue);
		System.out.println("Strict level soft assertion ends");
		s.assertAll();
		System.out.println("The END");
	}
	
	@Test(priority = 0)
	public void containsLevelSoftAssertion()
	{
		String expectedValue="Selenium";
		String actualValue="Selenium";
		System.out.println("Contains level soft assertion starts");
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualValue.contains(expectedValue),false);
		System.out.println("Contains level soft assertion ends");
		s.assertTrue(actualValue.contains(expectedValue));
		s.assertAll();
		System.out.println("End");
	}
}
