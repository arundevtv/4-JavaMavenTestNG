package excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SimpleDataRead {
	
	WebDriver driver;
	

	
	@Test
	public void LoginTest() throws IOException {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.saucedemo.com/v1/index.html");
		driver.manage().window().maximize();
		
		FileInputStream fileinput=new FileInputStream("D:\\My Java Works\\4-JavaMavenTestNG\\JavamavenTestNG\\Excel\\MyExcelFile2.xlsx");
		XSSFWorkbook workbook=new XSSFWorkbook(fileinput);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		
		driver.findElement(By.id("user-name")).sendKeys(sheet.getRow(0).getCell(0).getStringCellValue());
		driver.findElement(By.id("password")).sendKeys(sheet.getRow(0).getCell(1).getStringCellValue());
//അതായത് ഒരു ഫീൽഡിൽ നിന്ന് നമ്പേഴ്സ് മാത്രമുള്ള വാല്യൂ ആണ് സ്വീകരിക്കുന്നത് എങ്കിൽ ഇവിടെ ഏറെ കാണിക്കും. 
//അതുകൊണ്ട് അതു മാറ്റുന്നതിനായി എക്സിലിൽ ആ ഫീൽഡിലെ ഫോർമാറ്റ് സെൽസ് ക്ലിക്ക് ചെയ്തു അവിടെ നമ്പർ എന്നുള്ളത് മാറ്റി ടെക്സ്റ്റ് എന്ന് നൽകുക
		driver.findElement(By.id("login-button")).click();
		
		String expectedurl="https://www.saucedemo.com/v1/inventory.html";
		
		Assert.assertEquals(expectedurl, driver.getCurrentUrl()); //hard Assertion
		
		driver.quit();
	}

}
