package baseServices;

import api.model.request.SignUpRequest_withBuilder;
import baseUtilities.baseServices;
import io.restassured.response.Response;

import java.util.HashMap;

public class AuthServices extends baseServices { //only for payload + base path
    private static final String BASE_PATH="/api/auth";

    public Response login(Object payload) //used POJO class
    {
        return postRequest(payload,BASE_PATH + "login");
    }

    public Response signUp(SignUpRequest_withBuilder payload) //Used Builder with POJO
    {
        return postRequest(payload,BASE_PATH + "signup");
    }

    public Response forgotPassword(String email)
    {
        HashMap<String , String> map = new HashMap<>();
        map.put("email",email);
        return postRequest(map,BASE_PATH + "forgotPassword");
    }
}
