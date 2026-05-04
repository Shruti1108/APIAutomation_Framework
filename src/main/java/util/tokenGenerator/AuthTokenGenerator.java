package util.tokenGenerator;
import com.util.constanst.Roles;
import io.restassured.http.ContentType;
import com.util.POJO.Records.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.util.constanst.Roles.*;
import static io.restassured.RestAssured.given;

public class AuthTokenGenerator {

    private AuthTokenGenerator() {};

    private static Map<Roles,String> tokenCache =  new ConcurrentHashMap<>();

    public static String getToken(Roles role) {
        UserCredentials userCredentials = null;

        if (tokenCache.containsKey(role)) {
            if (role==FD) {
                userCredentials = new   UserCredentials("iamfd", "password");
            } else if (role==SUP) {
                userCredentials = new UserCredentials("iamsup", "password");
            } else if (role==ENG) {
                userCredentials = new UserCredentials("iameng", "password");
            } else if (role==QC) {
                userCredentials = new UserCredentials("iamqc", "password");
            }
        }
            String token = given().baseUri(com.api.utils.configManager_Final.getProperty("BASE_URI")).contentType(ContentType.JSON)
                    .body(userCredentials).when().post("login").then().log().ifValidationFails()
                    .statusCode(200)
                    .extract().body().jsonPath().getString("token");

        tokenCache.put(role, token);
            return token;

        }



}
