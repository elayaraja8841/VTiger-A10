package practice;
import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(genericUtility.ListenersImplementation.class)
public class TestNGPractice {

	@Test(priority = 2)	
	public void createUser()
		{
			
			System.out.println("User Created");
		}
	
	@Test(dependsOnMethods = "deleteUser",invocationCount = 3)
	public void modifyUser()
		{
			System.out.println("Modify");
		}
		
	@Test
	public void deleteUser()
		{
//			Assert.fail();
			System.out.println("Deleted");
		}
		
}
