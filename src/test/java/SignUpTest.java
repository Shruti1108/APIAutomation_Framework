import api.model.request.SignUpRequest_withBuilder;
import baseServices.AuthServices;
import io.restassured.response.Response;

public class SignUpTest {

    //create object of POJO class as builder class static i& call methid of builder class to pass body to request

    SignUpRequest_withBuilder blr = new SignUpRequest_withBuilder.Builder()
            .username("Saty")
            .password("Testing@123")
            .email("hjuh@gmail.com")
            .firstName("Satya")
            .lastNames("Nadela")
                    .build();

    AuthServices as = new AuthServices();
    Response res = as.signUp(blr);
}
//multi param in body used BUILDER class