import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.Test;

//POJO------>JSON(Serialization)  JSON------>POJO(De_Serialization)
public class SerializationDeSerialization {

    //POJO_____>JSON(Serialization)
    @Test
    void Serialization() throws JsonProcessingException {


         POJO pojo = new POJO();
         pojo.setName("John");
         pojo.setLoaction("Hyderabad");
         pojo.setPhone("9747449094");
         String [] arr = {"java", "C"};
         pojo.setCourse(arr);

        ObjectMapper de=new ObjectMapper();//converter
        String Jsonobj=de.writerWithDefaultPrettyPrinter().writeValueAsString(pojo);//jspn
        System.out.println(Jsonobj);




    }
    //JSON---->POJO(De-serialization)
    @Test
    void Deserialization() throws JsonProcessingException {

        String json="{\n" +
                "  \"name\" : \"John\",\n" +
                "  \"loaction\" : \"Hyderabad\",\n" +
                "  \"phone\" : \"9747449094\",\n" +
                "  \"course\" : [ \"java\", \"C\" ]\n" +
                "}";
     ObjectMapper de=new ObjectMapper();//converter
       POJO pojo =de.readValue(json, POJO.class);//object
       System.out.println("name"+pojo.getName());
    }
}
