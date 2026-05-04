import api.model.request.LoginRequest;
import api.model.response.LoginResponse;
import api.model.response.UserprofileManagametResponse;
import baseServices.AuthServices;
import baseServices.userProfilemanagementServices;
import io.restassured.response.Response;

public class GetProfileRequestTest {

    //get the token by login API
    AuthServices as = new AuthServices();
    Response res = as.login(new LoginRequest("Elon","Testing@1234"));

    LoginResponse ls =  res.as(LoginResponse.class);
    //System.out.println(LoginResponse.getToken());

    //call user profile mangament API

    userProfilemanagementServices usm = new userProfilemanagementServices();
    res = usm.getProfile();

    UserprofileManagametResponse response =  new UserprofileManagametResponse();
    System.out.println(res.getUsername());




}
