package Assert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WorkingWithHardAssert {

	@Test
	public void case1() {
		boolean a = true;
		boolean b = false;
		
		Assert.assertTrue(a);
		Assert.assertFalse(b);
		
		String x ="abc";
		String y = "xyz";
		String z = "abc";
		
		Assert.assertEquals(x,z);
		Assert.assertNotEquals(x, y);
		
		Object obj1 = null;
		Object obj2 = new Object();
		
		Assert.assertNull(obj1);
		Assert.assertNotNull(obj2);
		
		Assert.assertNull(new Object());
		
	}
	
}
