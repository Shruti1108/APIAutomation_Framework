
import api.model.request.LoginRequest;
import api.model.response.LoginResponse;
import baseServices.AuthServices;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LoginAPITest_v2_withPOJOs {

    @Test(description = "Login functonality Test")
    public void loginAPI() {

        LoginRequest loginRequest = new LoginRequest("Elon","Testing@123");//serialization call POJO class

        AuthServices as = new AuthServices();
        Response res = as.login(loginRequest); //calling HTTP request via base class

        LoginResponse ls =  res.as(LoginResponse.class);//deserealization
        System.out.println(res.body().asPrettyString());




    }

}
