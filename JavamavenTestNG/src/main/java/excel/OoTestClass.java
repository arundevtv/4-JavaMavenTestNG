package excel;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OoTestClass {
	

	    // @Test: TestNG ഉപയോഗിച്ച് എക്സിക്യൂട്ട് ചെയ്യേണ്ട Test Method
	    // dataProvider: ExcelDataProvider ക്ലാസ്സിലെ 'excelData' എന്ന DataProvider ഉപയോഗിക്കുന്നു.
	    @Test(dataProvider = "excelData", dataProviderClass = OoDataReadClass.class)
	    public void calculateTotalPriceTest(String productName, String priceStr, String quantityStr, String expectedTotalStr) {
	        
	        System.out.println("--- Test Case Execution Start ---");

// 1. Excel-ൽ നിന്ന് ലഭിച്ച ഡാറ്റയെ ആവശ്യമായ ഡാറ്റാ ടൈപ്പുകളിലേക്ക് മാറ്റുന്നു (Casting)
	        int price = Integer.parseInt(priceStr);
	        int quantity = Integer.parseInt(quantityStr);
	        int expectedTotal = Integer.parseInt(expectedTotalStr);

// 2. യഥാർത്ഥ പ്രവർത്തനം (Actual Action) - ഇവിടെ ഉൽപ്പന്നങ്ങളുടെ വില കണക്കാക്കുന്നു
	        int actualTotal = price * quantity;

	        System.out.println("Product: " + productName + 
	                           ", Price: " + price + 
	                           ", Quantity: " + quantity + 
	                           ", Actual Total: " + actualTotal);

	        // 3. ഫലം പരിശോധിക്കുന്നു (Assertion)
	        // Actual Total, Expected Total-നോട് തുല്യമാണോ എന്ന് നോക്കുന്നു.
	        Assert.assertEquals(actualTotal, expectedTotal, 
	                            "Error: Total price calculation is incorrect for product: " + productName);

	        System.out.println("Test Passed for product: " + productName);
	        System.out.println("--- Test Case Execution End ---\n");
	    }
	}


