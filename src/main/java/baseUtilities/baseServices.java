package baseUtilities;

import api.model.request.LoginRequest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class baseServices {

    public static final String BASE_URL = "http://64.227.160.186:8080";
    private RequestSpecification res;

    public baseServices()
    {

        res = given().baseUri(BASE_URL);
    }

    protected Response postRequest(Object paylaod, String endpoint)
    {
       return  res.contentType(ContentType.JSON).body(paylaod).post(endpoint); //combine here base_url,endpoint,body, as a part of request which is commmon
    }
    protected Response getRequest(String endpoint)
    {
        return res.get(endpoint);
    }

    protected void setToken(String token)
    {
      res.header("Autherization","Bearer "+token);
    }

    //Here we are making run time polymorphisam where i can pass anytyoe of POJO for payload
    // if we create the object of LoginRequest then only LoginRequest class data will be used but we need to make it lossely
    //couple wo create the boject of parent instead of chil i.e Objetc


}
