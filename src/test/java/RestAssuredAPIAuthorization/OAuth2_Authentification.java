package RestAssuredAPIAuthorization;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class OAuth2_Authentification {
    @Test
    public void OAuth2_AuthentificationTest() {
        String ClientID = "AWRDs0va6H3XNy03lXmbA1jGxZmhZB6fhsezajDvSKHqQgP2_za2C4q3rs6siaRTr5AQVNI6abY8dp4N";
        String ClientSecret = "EJWV8eX6a0Rdo3FQ3trm9ugKq0cINQqQkQQJL_akvdJSLGFLMNoxSm4Ua1zqC7ngHsI2n0vuzH5lrFFr";
        RestAssured.baseURI = "https://api-m.sandbox.paypal.com";

        // STEP 1 → Get OAuth2 token
        String ResponseBody =
            given()
                .auth().preemptive().basic(ClientID, ClientSecret)
                .header("Content-Type", "application/x-www-form-urlencoded")
                .formParam("grant_type", "client_credentials")
            .when()
                .post("/v1/oauth2/token")
            .then()
                .statusCode(200)
                .log().all()
                .extract().asString();

        // STEP 2 → Extract token
        JsonPath jpath = new JsonPath(ResponseBody);
        String accessToken = jpath.getString("access_token");
        String token_type = jpath.getString("token_type");

        System.out.println(accessToken);
        System.out.println(token_type);

        // STEP 3 → Call secured API
        given()
            .contentType("application/json")
            .header("Authorization", token_type + " " + accessToken)
            .queryParam("page", 3)
            .queryParam("page_size", "4")
            .queryParam("total_count_required", "true")
        .when()
            .get("/v1/invoicing/invoices")
        .then()
            .statusCode(200)
            .log().all();
    }
}



