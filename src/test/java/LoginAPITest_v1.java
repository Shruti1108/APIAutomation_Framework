
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LoginAPITest_v1 {

    @Test(description = "Login functonality Test")
    public void loginAPI() {


        Response res = given()
                .baseUri("http://64.227.160.186:8080")
                .header("Content-Type","application/json")
                .header("accept" ,"application/json'")
                .body("{\"username\": \"Elon\",\"password\": \"Testing@123\"}")
                .when()
                .post("/api/auth/login")
                .then()
                .log().all()
                .statusCode(200)
                .extract().response();
        System.out.println(res.body().asPrettyString());




    }

}
