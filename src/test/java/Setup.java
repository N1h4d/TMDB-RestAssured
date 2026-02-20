import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import net.datafaker.Faker;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.baseURI;

public class Setup {

    Faker randomYaradici = new Faker();
    RequestSpecification reqSpec;

    @BeforeClass
    public void preRequest(){
        baseURI = "https://api.themoviedb.org/3";

        reqSpec = new RequestSpecBuilder()
                .addHeader("Authorization","Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIxZGYzMWI5ZGM0YTlmMTNhOGY0MDkyODY1NzQwYmUxZiIsIm5iZiI6MTc3MTYxMTQ4MS45MzI5OTk4LCJzdWIiOiI2OTk4YTU1OTRmN2Y5MTc5NmUzMDI5MWIiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.qWyoKChB645DImZhkr0sMRYfLVo7NfZ1PRPCZg0njWY")
                .setContentType(ContentType.JSON)
                .build();
    }
}