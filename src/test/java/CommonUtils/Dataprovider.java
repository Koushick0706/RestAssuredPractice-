package CommonUtils;

import java.util.ArrayList;
import java.util.HashMap;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Dataprovider {
	
	private static final Dataprovider getutils = new Dataprovider();
	
	public static Dataprovider getInstance(){
		return getutils;
	}
	
	Fillo fillo;
	Connection connection;
	
	public HashMap<String, String> extractExcelData(String testCaseID, String sheetName) throws FilloException
		{
		HashMap<String, String> excelHashMapValues = new HashMap<String, String>();
		fillo = new Fillo();
		connection = fillo.getConnection("src/test/resources/testdata/petstore.xlsx");
		String strQuery ="select * from "+ sheetName +" where testcaseID='"+testCaseID+"'"; 
		Recordset recordset = connection.executeQuery(strQuery);
		while (recordset.next()) {
			ArrayList<String> ColCollection = recordset.getFieldNames();
			int Iter;
			int size = ColCollection.size();
			for (Iter = 0; Iter <= (size - 1); Iter++) {
				String ColName = ColCollection.get(Iter);
				String ColValue = recordset.getField(ColName);
				excelHashMapValues.put(ColName, ColValue);
			}
		}

		recordset.close();
		connection.close();
		return excelHashMapValues;
	}
	
	



}
