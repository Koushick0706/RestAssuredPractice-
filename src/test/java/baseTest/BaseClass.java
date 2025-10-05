package baseTest;

import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.jupiter.api.BeforeAll;

import CommonUtils.Dataprovider;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseClass {
	
	public static RequestSpecification httpreq;
	public static Response response;
	public static Logger logger;
	public static Map<String, String> addParms = new HashMap<>();
	public static HashMap<String, String> excelhashmapValues = new HashMap<>();
	
	@BeforeAll
	public static void setup() {
		try {
		RestAssured.baseURI="https://petstore.swagger.io";
		logger = Logger.getLogger("Pet Store API .... Base Class Configiring...");
		PropertyConfigurator.configure("log4j.properties");
		logger.setLevel(Level.DEBUG);
		addParms.put("status", "available");
		excelhashmapValues = Dataprovider.getInstance().extractExcelData("TC_002", "createPet");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
