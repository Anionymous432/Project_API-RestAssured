import com.fasterxml.jackson.databind.jsonschema.JsonSchema;

import static io.restassured.RestAssured.*;

import io.restassured.matcher.RestAssuredMatchers;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;


public class SchemaValidation {
    @Test(priority = 1)
    void JsonSchemaValidation()
    {
        //for json to json-schema conversion we can usehttps://jsonformatter.org/json-to-jsonschema
        given()
                .when()
                .get("http://localhost:3000/book")
                .then()
                .assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("StoreSchemaJson.json"))
                .log().all();

    }
    @Test(priority = 2)
    void XmlSchemaValidation()
    {
        //for xml to xml-schema(.xsd) conversion we can use https://xmlformatter.org/xml-to-xsd/
        given()
        .when()
                .get("http://127.0.0.1:5000/courses")
                .then()
                .assertThat().body(RestAssuredMatchers.matchesXsdInClasspath("CoursesxmlSchema.xsd"))
                .log().all();
    }
}
