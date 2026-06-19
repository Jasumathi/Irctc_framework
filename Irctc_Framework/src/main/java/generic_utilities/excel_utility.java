package generic_utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excel_utility {

	public String readFromExcelFile(String SheetName, int rowno, int colno) throws Throwable{
		FileInputStream fis = new FileInputStream("./src/test/resources/data.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(SheetName).getRow(rowno).getCell(colno).getStringCellValue();
		wb.close();
		return data;
		
	}

}
