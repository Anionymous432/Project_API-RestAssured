import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;

public class FileUploade {

    File src=new File("C:\\Users\\Vijay\\Downloads\\ascii-art.txt");
    File src1=new File("C:\\Users\\Vijay\\Downloads\\Lecture+2.txt");

    //When large number file we will use File array.it is not effcient
    //File[] filearr={src,src1};
    @Test
    void FileUploader(){
       /* given()
                .multiPart("file",src)
                .contentType("multipart/form-data")
                .when()
                .post("http://localhost:8080/upload")
                .then()
                .statusCode(200)
                .log().all();*/
        //multipart file upload with additional form data
        given()
                .multiPart("files",src)
                .multiPart("files",src1)
//                .multiPart("files",filearr)//for array use only
                .contentType("multipart/form-data")
                .when()
                .post("http://localhost:8080/uploadMultiple")
                .then()
                .statusCode(200)
                .log().all();
    }
    @Test(priority = 1)
    void FileDownload(){
        given()
                .when()
                .get("http://localhost:8080/fileDownload")
                .then()
                .statusCode(200)
                .log().all();
    }
}
