import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import io.restassured.http.ContentType;

class GeneratedRestAssuredFunctionalTest {
    private static final String BASE_URL = System.getenv().getOrDefault("BASE_URL", "http://localhost:53073");

    @Test
    void POST__api_users_register_returns_success_UserController() {
        // Tests: UserController → POST /api/users/register
        given()
            .baseUri(BASE_URL)
        .when()
            .post("/api/users/register")
        .then()
            .statusCode(200);
    }

    @Test
    void POST__api_users_login_returns_success_UserController() {
        // Tests: UserController → POST /api/users/login
        given()
            .baseUri(BASE_URL)
        .when()
            .post("/api/users/login")
        .then()
            .statusCode(200);
    }

    @Test
    void GET__api_users_profile_email_returns_success_UserController() {
        // Tests: UserController → GET /api/users/profile/{email}
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/users/profile/{email}")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void GET__api_users_colleagues_email_returns_success_UserController() {
        // Tests: UserController → GET /api/users/colleagues/{email}
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/users/colleagues/{email}")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void Spring_Boot_actuator_health_endpoint_responds() {
        // Tests: SpringBootActuator → GET /actuator/health
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/actuator/health")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void Get_user_profile_with_valid_email() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/users/profile/johndoe@example.com")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void Get_user_profile_with_invalid_email() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/users/profile/invalidemail@example.com")
        .then()
            .statusCode(404);
    }

    @Test
    void Get_colleagues_for_a_user_with_valid_email() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/users/colleagues/johndoe@example.com")
        .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void Get_colleagues_for_a_user_with_invalid_email() {
        given()
            .baseUri(BASE_URL)
        .when()
            .get("/api/users/colleagues/invalidemail@example.com")
        .then()
            .statusCode(404);
    }
}
