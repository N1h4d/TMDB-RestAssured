import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class Movies extends Setup {

    static final int MOVIE_ID = 550;
    static final String LIST_ID = "8635048-asef";

    @Test(priority = 1)
    public void getMovieDetails() {
        given()
                .spec(reqSpec)
                .log().uri()
                .when()
                .get("/movie/"+MOVIE_ID)
                .then()
                .log().body()
                .statusCode(200)
                .body("id", equalTo(MOVIE_ID))
                .body("title", notNullValue())
                .body("overview", notNullValue())
                .body("release_date", notNullValue());
    }

    @Test(priority = 2)
    public void getMovieLists() {
        given()
                .spec(reqSpec)
                .when()
                .get("/movie/"+MOVIE_ID+"/lists")
                .then()
                .log().body()
                .statusCode(200)
                .body("results", notNullValue())
                .body("page", equalTo(1));
    }

    @Test(priority = 3)
    public void addRating() {
        String ratingBody = """
        {
          "value": 8.5
        }
        """;

        given()
                .spec(reqSpec)
                .body(ratingBody)
                .when()
                .post("/movie/"+MOVIE_ID+"/rating")
                .then()
                .log().body()
                .statusCode(201)
                .body("success", equalTo(true))
                .body("status_message", containsStringIgnoringCase("success"));
    }

    @Test(priority = 4, dependsOnMethods = "addRating")
    public void deleteRating() {
        given()
                .spec(reqSpec)
                .when()
                .delete("/movie/"+MOVIE_ID+"/rating")
                .then()
                .log().body()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("status_code", equalTo(13))
                .body("status_message", containsString("delete"));
    }

    @Test(priority = 5)
    public void addMovieToList() {
        int id = randomYaradici.number().numberBetween(1, 500);
        String addMovieBody = """
        {
          "media_id": """ + id + """
        }
        """;

        given()
                .spec(reqSpec)
                .body(addMovieBody)
                .when()
                .post("/list/"+LIST_ID+"/add_item")
                .then()
                .log().body()
                .statusCode(201)
                .body("success", equalTo(true))
                .body("status_message", containsString("success"));
    }
}