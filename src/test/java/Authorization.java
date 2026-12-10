import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class Authorization {


    /* Authentication:Authentication is the process of verifying a user’s identity. It ensures that the person or system attempting to access a resource is legitimate by validating credentials such as passwords, one-time pins, biometrics, or multi-factor authentication (MFA) methods
    *For example, entering a username and password to log into an email account is authentication
    *Authentication is always the first step in the security process.*/

    /* Authorization:Authorization determines the access rights and permissions of an authenticated user. It decides what resources the user can access and what actions they are allowed to perform
    *It defines what resources a user can access and what actions they can perform, such as reading, writing, or deleting files, or accessing administrative functions
    * user may be authenticated to log into a system but only authorized to use standard applications, while administrative tools remain restricted
     */


@Test(priority = 1)
    void BasicAuth(){
        given()
                .auth().basic("postman", "password")
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated", equalTo(true))
                .log().all();
    }

    @Test(priority = 2)
    void DigestAuth(){
        given()
                .auth().digest("postman", "password")
                .when()
                .get("https://postman-echo.com/digest-auth")
                .then()
                .statusCode(200)
                .body("authenticated", equalTo(true))
                .log().all();
    }

    @Test(priority = 3)
    void Preemptive(){
        given()
                .auth().preemptive().basic("postman", "password")
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated", equalTo(true))
                .log().all();
    }
    @Test(priority = 4)
    void BearerToken(){

        String BearerToken = " Bearer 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";
        given()
                .header("Authorization", BearerToken)
                .when()
                    .get("https://api.github.com/user/repos")
                .then()
                .statusCode(200)
                .log().all();
    }
    @Test(priority = 5)
    void Oauth2(){
        given()
               // .auth().oauth("consumerKey","consumerSecret","accessToken","accessTokenSecret")//Oauth1.0
                .auth().oauth2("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")//Oauth2.0
                .when()
                .get("https://api.github.com/user/repos")
                .then()
                .statusCode(200)
                .log().all();
    }
    @Test(priority = 6)
    void APIKeyAuth(){

       //Method-1
       /* given()
                .queryParam("apikey", "9759848631590fde27f30")//API Key Authentication
                .when()
                .get("https://api.openweathermap.org/data/2.5/weather?q=London&mode=xml&apikey=9759848631590fde27f309f23c4134d3")
                .then()
                .statusCode(200)
                .log().all();*/
        given()
                .queryParam("appid", "9759848631590fde27f309f23c4134d3")//API Key Authentication
                .pathParams("mypath","data/2.5/weather")
                .queryParam("q","London")
                .queryParam("mode","xml")
                .when()
                .get("https://api.openweathermap.org/{mypath}")
                .then()
                .statusCode(200)
                .log().all();


    }

}
