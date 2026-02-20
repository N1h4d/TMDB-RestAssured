import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class Account extends Setup {

    static int accountId; // Breaking Bad

    @Test(priority = 1)
    public void getAccount() {
        accountId =
                given()
                        .spec(reqSpec)
                        .log().uri()
                        .when()
                        .get("/account")
                        .then()
                        .log().body()
                        .statusCode(200)
                        .body("id", notNullValue())
                        .extract()
                        .path("id");

        System.out.println("Account ID: " + accountId);
    }

    @Test(priority = 2)
    public void addFavorite() {
        String favoriteBody = """
        {
          "media_type": "movie",
          "media_id": 550,
          "favorite": true
        }
        """;

        given()
                .spec(reqSpec)
                .body(favoriteBody)
                .when()
                .post("/account/"+accountId+"/favorite")
                .then()
                .log().body()
                .statusCode(201)
                .body("status_message", containsString("success"));
    }

    @Test(priority = 3)
    public void addToWatchlist() {
        String watchlistBody = """
        {
          "media_type": "movie",
          "media_id": 11,
          "watchlist": true
        }
        """;

        given()
                .spec(reqSpec)
                .body(watchlistBody)
                .when()
                .post("/account/"+accountId+"/watchlist")
                .then()
                .log().body()
                .statusCode(201)
                .body("status_message", containsString("success"));
    }

    @Test(priority = 4)
    public void getFavoriteMovies() {
        given()
                .spec(reqSpec)
                .log().uri()
                .when()
                .get("/account/"+accountId+"/favorite/movies")
                .then()
                .log().body()
                .statusCode(200)
                .body("results", notNullValue())
                .body("results[0].id", notNullValue());
    }

    @Test(priority = 5)
    public void getFavoriteTv() {
        given()
                .spec(reqSpec)
                .when()
                .get("/account/"+accountId+"/favorite/tv")
                .then()
                .log().body()
                .statusCode(200)
                .body("results", notNullValue());
    }

    @Test(priority = 6)
    public void getRatedMovies() {
        given()
                .spec(reqSpec)
                .when()
                .get("/account/"+accountId+"/rated/movies")
                .then()
                .log().body()
                .statusCode(200)
                .body("results", notNullValue());
    }

    @Test(priority = 7)
    public void getRatedTv() {
        given()
                .spec(reqSpec)
                .when()
                .get("/account/"+accountId+"/rated/tv")
                .then()
                .log().body()
                .statusCode(200)
                .body("results", notNullValue());
    }

    @Test(priority = 8)
    public void getWatchlistMovies() {
        given()
                .spec(reqSpec)
                .when()
                .get("/account/"+accountId+"/watchlist/movies")
                .then()
                .log().body()
                .statusCode(200)
                .body("results", notNullValue());
    }

    @Test(priority = 9)
    public void getWatchlistTv() {
        given()
                .spec(reqSpec)
                .when()
                .get("/account/"+accountId+"/watchlist/tv")
                .then()
                .log().body()
                .statusCode(200)
                .body("results", notNullValue());
    }
}