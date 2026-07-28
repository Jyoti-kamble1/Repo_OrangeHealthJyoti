package Order_Now;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.ty.orangehealth.business_utility.BaseClassTest;
import com.ty.orangehealth.object_repository.HomePage;

public class OrderNowTest extends BaseClassTest{
	@Test
	public void buttonIsDisplyedTest()
	{
		HomePage hp=new HomePage(sdriver);
		boolean res = hp.getOrderNowBtn().isDisplayed();
		assertTrue(res);
	}
	@Test
	public void buttonIsEnableTest()
	{
		HomePage hp=new HomePage(sdriver);
		boolean res = hp.getOrderNowBtn().isEnabled();
		assertTrue(res);
	}

}
