package excelread;

import java.io.IOException;

public class ExcelMain {
	public static void main(String[]args) throws IOException 
	{
		System.out.println(ExcelRead.readIntegerData(1, 2));
		System.out.println(ExcelRead.readStringData(1, 1));
	}
}
