package restAssuredPratice;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;

import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

import CommonUtils.Utils;
import baseTest.BaseClass;
import io.restassured.RestAssured;
import io.restassured.response.Response;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class petstoreAPI extends BaseClass {

	private static String petid;
	@Test
	@Order(1)
//	@Disabled("Skipping for now")
	public void getPetByStatus(){
		logger.info("-----In Test Class for Get API for findByStatus the PetStore------");
		Response response = RestAssured.given()
				.accept("application/json")
				.params(addParms)
				.get("/v2/pet/findByStatus");
		logger.info("------response Headers-------");
		logger.info(response.statusLine());
		logger.info(response.headers());
		logger.info("-----response--------");
//		logger.info(response.asPrettyString());
		logger.info("------Assertions-------");
		Assertions.assertThat(response.getStatusCode()).as("status code is equal To").isEqualTo(200);
		Assertions.assertThat(response.getBody()).as("ResponseBody").isNotNull();
		Assertions.assertThat(response.getStatusLine()).as("Check Status Line").isEqualTo("HTTP/1.1 200 OK");
		Assertions.assertThat(response.getHeader("Content-Type")).as("header is").isEqualTo("application/json");
		DocumentContext json = JsonPath.parse(response.asPrettyString());
		String status = json.read("$.[2].status");
		String id = json.read("$.[2].id").toString();
		Assertions.assertThat(status).as("Status Message is ").isEqualTo("available");
		Assertions.assertThat(id).as("id is ").isNotNull();
		
	}
	
	
	@Test
	@Order(2)
//	@Disabled("Skipping for now")
	public void createPet() {
		logger.info("-----In Test Class for Post API for addPet the PetStore------");
		String  json = Utils.getInstance().getCreatePetOrUpdatePet();
		Response  response = RestAssured.given()
				.accept("application/json")
				.contentType("application/json")
				.body(json)
				.post("/v2/pet");
		logger.info("------response Headers-------");
		logger.info(response.statusLine());
		logger.info(response.headers());
		logger.info("-----response--------");
//		logger.info(response.asPrettyString());
		logger.info("------Assertions-------");
		Assertions.assertThat(response.getStatusCode()).as("status code is equal To").isEqualTo(200);
		Assertions.assertThat(response.getBody()).as("ResponseBody").isNotNull();
		Assertions.assertThat(response.getStatusLine()).as("Check Status Line").isEqualTo("HTTP/1.1 200 OK");
		Assertions.assertThat(response.getHeader("Content-Type")).as("header is").isEqualTo("application/json");
		petid = response.jsonPath().getString("id");
		DocumentContext getjson = JsonPath.parse(response.asPrettyString());
		String status = getjson.read("$.status");
		String id = getjson.read("$.id").toString();
		Assertions.assertThat(status).as("Status Message is ").isEqualTo(excelhashmapValues.get("status"));
		Assertions.assertThat(id).as("id is ").as("ID is equal to").isEqualTo(excelhashmapValues.get("id"));
		Assertions.assertThat(petid).as("id is ").isNotNull();

	}


	@Test
	@Order(3)
//	@Disabled("Skipping for now")
	public void getPetById() {
		try {
			logger.info("-----In Test Class for get API for getPetById the PetStore------");
			Thread.sleep(2000);
			String id = excelhashmapValues.get("id");
			System.out.println(id);
			Response response = RestAssured.given()
					.accept("application/json")
					.pathParam("petId", id)
					.get("/v2/pet/{petId}");

			logger.info("------response Headers-------");
			logger.info(response.statusLine());
			logger.info(response.headers());
			logger.info("-----response--------");
			logger.info(response.asPrettyString());
			logger.info("------Assertions-------");
			Assertions.assertThat(response.getStatusCode()).as("status code is equal To").isEqualTo(200);
			Assertions.assertThat(response.getBody()).as("ResponseBody").isNotNull();
			Assertions.assertThat(response.getStatusLine()).as("Check Status Line").isEqualTo("HTTP/1.1 200 OK");
			Assertions.assertThat(response.getHeader("Content-Type")).as("header is").isEqualTo("application/json");
			String name = response.jsonPath().getString("name");
		}catch (Exception e){
			e.printStackTrace();
		}
	}


	@Test
	@Order(4)
//	@Disabled("Skipping for now")
	public void UpdatePetIdStatus() {
		logger.info("-----In Test Class for Post API for update status the PetStore------");
		Response response = RestAssured.given()
				.accept("application/json")
				.contentType("application/x-www-form-urlencoded")
				.pathParam("petId", excelhashmapValues.get("id"))
				.formParam("name",excelhashmapValues.get("name"))
				.formParam("status","pending")
				.post("/v2/pet/{petId}");

		logger.info("------response Headers-------");
		logger.info(response.statusLine());
		logger.info(response.headers());
		logger.info("-----response--------");
		logger.info(response.asPrettyString());
		logger.info("------Assertions-------");
		Assertions.assertThat(response.getStatusCode()).as("status code is equal To").isEqualTo(200);
		Assertions.assertThat(response.getBody()).as("ResponseBody").isNotNull();
		Assertions.assertThat(response.getStatusLine()).as("Check Status Line").isEqualTo("HTTP/1.1 200 OK");
		Assertions.assertThat(response.getHeader("Content-Type")).as("header is").isEqualTo("application/json");

	}
	
	@Test
	@Order(5)
//	@Disabled("Skipping for now")
	public void UpdatePet() {
		logger.info("-----In Test Class for Put API for updatePet the PetStore------");
		String  json = Utils.getInstance().getCreatePetOrUpdatePet();
		Response  response = RestAssured.given()
				.accept("application/json")
				.contentType("application/json")
				.body(json)
				.post("/v2/pet");
		logger.info("------response Headers-------");
		logger.info(response.statusLine());
		logger.info(response.headers());
		logger.info("-----response--------");
		logger.info(response.asPrettyString());
		logger.info("------Assertions-------");
		Assertions.assertThat(response.getStatusCode()).as("status code is equal To").isEqualTo(200);
		Assertions.assertThat(response.getBody()).as("ResponseBody").isNotNull();
		Assertions.assertThat(response.getStatusLine()).as("Check Status Line").isEqualTo("HTTP/1.1 200 OK");
		Assertions.assertThat(response.getHeader("Content-Type")).as("header is").isEqualTo("application/json");
		String id = response.jsonPath().getString("id");
		String status = response.jsonPath().getString("status");
		String categoryName = response.jsonPath().getString("category.name");
		String photoUrl = response.jsonPath().getString("photoUrls[0]");
		Assertions.assertThat(status).as("Status Message is ").isEqualTo(excelhashmapValues.get("status"));
		Assertions.assertThat(categoryName).as("id is ").as("ID is equal to").isEqualTo(excelhashmapValues.get("category.name"));
		Assertions.assertThat(photoUrl).as("Check the Photo URL").isEqualToIgnoringCase(excelhashmapValues.get("photoUrls"));
		Assertions.assertThat(id).as("id is ").as("is same as").isEqualTo(excelhashmapValues.get("id"));
	}
	
	@Test
	@Order(6)
//	@Disabled("Skipping for now")
	public void DeletePet() {
		logger.info("-----In Test Class for Delete API for delete the PetStore------");
		String id = excelhashmapValues.get("id");
		System.out.println(id);
		Response response = RestAssured.given()
				.accept("application/json")
				.pathParam("petId", id)
				.delete("/v2/pet/{petId}");

		logger.info("------response Headers-------");
		logger.info(response.statusLine());
		logger.info(response.headers());
		logger.info("-----response--------");
		logger.info(response.asPrettyString());
		logger.info("------Assertions-------");
		Assertions.assertThat(response.getStatusCode()).as("status code is equal To").isEqualTo(200);
		Assertions.assertThat(response.getBody()).as("ResponseBody").isNotNull();
		Assertions.assertThat(response.getStatusLine()).as("Check Status Line").isEqualTo("HTTP/1.1 200 OK");
		Assertions.assertThat(response.getHeader("Content-Type")).as("header is").isEqualTo("application/json");
		String code = response.jsonPath().getString("code");
		String type = response.jsonPath().getString("type");
		String message = response.jsonPath().getString("message");

		Assertions.assertThat(code).as("check the code is").isEqualTo("200");
		Assertions.assertThat(message).as("check the message").isEqualTo(excelhashmapValues.get("id"));
		Assertions.assertThat(type).as("check the type is same as Id").isEqualTo("unknown");
	}

}
