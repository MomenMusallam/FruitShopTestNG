package FruitShop;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import java.util.ArrayList;
import java.util.Arrays;

public class FruitShopTest {

	ArrayList<String> cart = new ArrayList<>(Arrays.asList("Oranges", "Banana", "Apple", "Strawberry"));

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("Welcome to the fruit shop");
	}

	@Test(priority = 1)
	public void cartShouldContainFourItems() {
		Assert.assertEquals(cart.size(), 4);
	}

	@Test(priority = 3)
	public void secondItemShouldBeBanana() {
		Assert.assertEquals(cart.get(1), "Banana");
	}

	@Test(priority = 2)
	public void cartShouldNotContainPineapple() {
		Assert.assertFalse(cart.contains("Pineapple"));
	}

	@Test(priority = 4)
	public void numberOfItemsShouldBecomeFiveAfterAddingMango() {
		cart.add("Mango");
		Assert.assertEquals(cart.size(), 5);
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("Goodbye and see you later");
	}
}