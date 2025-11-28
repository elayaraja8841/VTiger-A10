package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice {
	@Test(priority = 1)
	public void strictlevelHardAssertion()
	{
		String expectedValue ="Java";
		String actualValue="Java";
		System.out.println("Strict level hard assertion starts");
		Assert.assertEquals(actualValue, expectedValue);
		System.out.println("Strict level hard assertion ends");
	}
	
	@Test(priority = 2)
	public void partiallevelHardAssertion()
	{
		String expectedValue ="Java";
		String actualValue="aJavaaaa";	
		System.out.println("================================");
		System.out.println("contains level hard assertion starts");
		Assert.assertEquals(actualValue.contains(expectedValue),true);
		System.out.println("contains level hard assertion ends");
		Assert.assertTrue(actualValue.contains(expectedValue));
		System.out.println("END");
	}
}
