package restAssuredPratice;

import baseTest.BaseClass;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

public class ReqResAPI extends BaseClass {

//    @Test
    public void getusers(){

       Response res =  RestAssured.given()
               .accept("application/json")
                .header("x-api-key","reqres-free-v1")
                .get("/api/users");

       logger.info(res.body().prettyPrint());

    }
}
