import io.restassured.path.xml.XmlPath;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.testng.Assert.assertEquals;

public class ParsingXMLResponsedata {

    @Test
    void getUsers() throws Exception{
      //Approch1--->Simple
        /*given()
                .contentType("application/xml")
                .when()
                .get("http://localhost:5000/courses")
                .then()
                .statusCode(200)
                .body("Course.item[0].courseName",equalTo("Computer Science"))
                .log().body();*/

        //Approch2---->Storing response into Variable
        /*Response res=given()
                .contentType("application/xml")
                .when()
                .get("http://localhost:5000/courses");

        assertEquals(res.statusCode(),200);
        Assert.assertEquals(res.header("Content-Type"),"application/xml; charset=utf-8");

        String CourseNamw=res.xmlPath().getString("Course.item[0].courseName");
        assertEquals(CourseNamw,"Computer Science");*/

        //Approch 3---->Dynamically Parsing
        Response res= given()
                .when()
                .get("http://localhost:5000/courses");
        XmlPath xmlPath=new XmlPath(res.asString());

        boolean status=false;
        List<String> coursename=xmlPath.getList("Course.item.courseName");
        for(String courseName:coursename){

            if(courseName.equals("Computer Science")){
                status=true;
                System.out.println("coursename is "+courseName);
                break;
            }
        }
        Assert.assertTrue(status);









    }
}
