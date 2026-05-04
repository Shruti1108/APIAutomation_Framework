import baseServices.AuthServices;
import io.restassured.response.Response;

public class forgotPassword {


    public void forgotPassword(String email)
    {
    AuthServices aus = new AuthServices();

    Response res = aus.forgotPassword("hgjg@gmail.com");

   System.out.println(res.body().asPrettyString());


}

}
