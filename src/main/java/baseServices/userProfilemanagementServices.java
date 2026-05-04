package baseServices;

import baseUtilities.baseServices;
import io.restassured.response.Response;

public class userProfilemanagementServices extends baseServices {

    private static final String BASE_PATH = "/api/users";

    public Response getProfile()
    {

        return getRequest(BASE_PATH+"/profile");

    }


}
