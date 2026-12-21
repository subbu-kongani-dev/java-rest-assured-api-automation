package io.github.subbu_kongani_dev.api.client;

// Rest Assured imports
import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

// Project imports
import io.github.subbu_kongani_dev.api.config.Config;
import io.github.subbu_kongani_dev.api.model.AuthRequest;
import io.github.subbu_kongani_dev.api.model.AuthResponse;
import io.github.subbu_kongani_dev.api.spec.RequestSpecFactory;

public class AuthClient {

    private static final String AUTH_ENDPOINT = "/auth";

    /**
     * Generates an authentication token
     * 
     * @return authentication token
     */
    public String generateToken() {

        // Create authentication request
        AuthRequest authRequest = new AuthRequest(Config.getUsername(), Config.getPassword());

        // Send POST request
        Response response = given().spec(RequestSpecFactory.getRequestSpec())
            .contentType(ContentType.JSON)
            .body(authRequest)
            .when()
            .post(AUTH_ENDPOINT);

        // Validate HTTP Response
        response.then()
            .statusCode(200);

        // Deserialize JSON response
        AuthResponse authResponse = response.as(AuthResponse.class);

        // Return Authentication token
        return authResponse.getToken();

    }

}
