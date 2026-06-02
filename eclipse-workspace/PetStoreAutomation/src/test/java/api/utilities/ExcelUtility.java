
	package api.utilities;

	import java.io.FileInputStream;
	import java.io.FileOutputStream;
	import java.io.IOException;

	import org.apache.poi.xssf.usermodel.XSSFCell;
	import org.apache.poi.xssf.usermodel.XSSFRow;
	import org.apache.poi.xssf.usermodel.XSSFSheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class ExcelUtility {

	    public FileInputStream fi;
	    public FileOutputStream fo;
	    public XSSFWorkbook wb;
	    public XSSFSheet ws;
	    public XSSFRow row;
	    public XSSFCell cell;

	    String path;

	    public ExcelUtility(String path) {
	        this.path = path;
	    }

	    public int getRowCount(String sheetName) throws IOException {
	        fi = new FileInputStream(path);
	        wb = new XSSFWorkbook(fi);
	        ws = wb.getSheet(sheetName);

	        int rowCount = ws.getLastRowNum();

	        wb.close();
	        fi.close();

	        return rowCount;
	    }

	    public int getCellCount(String sheetName, int rownum) throws IOException {
	        fi = new FileInputStream(path);
	        wb = new XSSFWorkbook(fi);
	        ws = wb.getSheet(sheetName);
	        row = ws.getRow(rownum);

	        int cellCount = row.getLastCellNum();

	        wb.close();
	        fi.close();

	        return cellCount;
	    }

	    public String getCellData(String sheetName, int rownum, int colnum) throws IOException {

	        fi = new FileInputStream(path);
	        wb = new XSSFWorkbook(fi);
	        ws = wb.getSheet(sheetName);

	        row = ws.getRow(rownum);
	        cell = row.getCell(colnum);

	        String data = "";

	        try {
	            data = cell.toString();
	        } catch (Exception e) {
	            data = "";
	        }

	        wb.close();
	        fi.close();

	        return data;
	    }

	    public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException {

	        fi = new FileInputStream(path);
	        wb = new XSSFWorkbook(fi);
	        ws = wb.getSheet(sheetName);

	        row = ws.getRow(rownum);

	        if (row == null)
	            row = ws.createRow(rownum);

	        cell = row.getCell(colnum);

	        if (cell == null)
	            cell = row.createCell(colnum);

	        cell.setCellValue(data);

	        fo = new FileOutputStream(path);
	        wb.write(fo);

	        wb.close();
	        fi.close();
	        fo.close();
	    }
	}

