package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;


public class OoDataReadClass {





	    /**
	     * TestNG-ക്ക് ഡാറ്റ നൽകുന്ന രീതി.
	     * Excel ഫയലിൽ നിന്ന് ഡാറ്റ വായിക്കുന്നു.
	     */
	    @DataProvider(name = "excelData")
	    public Object[][] getExcelData() throws IOException {
	        // Excel ഫയലിൻ്റെ പാത്ത്
	        
	 String path = System.getProperty("user.dir") 
	                + "/excel folder/dataexcel123.xlsx";

	 FileInputStream inputStream = new FileInputStream(path);
	 XSSFWorkbook workbook=new XSSFWorkbook(inputStream);
	 XSSFSheet sheet=workbook.getSheet("Sheet1");

	// ഹെഡർ ഒഴിവാക്കി ഡാറ്റയുടെ വരികളും നിരകളും കണ്ടെത്തുന്നു.
	int rowCount = sheet.getLastRowNum(); // മൊത്തം വരികൾ (0 മുതൽ)
	int colCount = sheet.getRow(0).getLastCellNum(); // മൊത്തം നിരകൾ

// TestNG-യുടെ @DataProvider-ന് വേണ്ട ഡാറ്റാ ഫോർമാറ്റ്
	Object[][] data = new Object[rowCount][colCount];

	 // 1-ആം വരി മുതൽ (index 1) ഡാറ്റ വായിച്ച് Object[][] -ലേക്ക് മാറ്റുന്നു
	  for (int i = 1; i <= rowCount; i++) { // വരികൾ (i=1 മുതൽ തുടങ്ങുന്നത് ഹെഡർ ഒഴിവാക്കാൻ)
	     XSSFRow row = sheet.getRow(i);
	      for (int j = 0; j < colCount; j++) { // നിരകൾ (j=0 മുതൽ)
	     XSSFCell cell = row.getCell(j);
	                
	      // സെല്ലിലെ ഡാറ്റാ തരം അനുസരിച്ച് String ആയി മാറ്റുന്നു
	      String cellValue = "";
	      if (cell != null) {
	      switch (cell.getCellType()) {
	      case STRING:
	      cellValue = cell.getStringCellValue();
	      break;
	      case NUMERIC:
	      // Numeric ഡാറ്റ Integer ആയി എടുക്കുന്നു
	      cellValue = String.valueOf((int) cell.getNumericCellValue());
	      break;
	      default:
	      cellValue = "";
	      break;
	       }
	                }
	 data[i-1][j] = cellValue; // Object[][] ൽ i-1 (0 മുതൽ) ആയി ഡാറ്റ ചേർക്കുന്നു
	            }
	        }

	        workbook.close();
	        inputStream.close();
	        return data;
	    }
	}

