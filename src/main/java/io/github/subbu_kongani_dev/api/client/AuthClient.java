
package io.github.subbu_kongani_dev.api.client;

import io.github.subbu_kongani_dev.api.config.Config;
import io.github.subbu_kongani_dev.api.model.AuthRequest;
import io.github.subbu_kongani_dev.api.model.AuthResponse;
import io.github.subbu_kongani_dev.api.spec.RequestSpecFactory;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/**
 * Client responsible for authentication operations supported by the API.
 *
 * <p>This client provides methods to authenticate with the API
 * and retrieve an authentication token for subsequent secured requests.</p>
 *
 * <p>It uses the centralized request specification provided by
 * {@link RequestSpecFactory} to maintain consistent HTTP configuration.</p>
 */
public class AuthClient {

    /** API endpoint used to generate an authentication token. */
    private static final String AUTH_ENDPOINT = "/auth";

    /**
     * Authenticates using the configured API credentials and generates
     * an authentication token.
     *
     * <p>The method sends a POST request to the authentication endpoint
     * with the configured username and password. A successful response
     * is expected to return HTTP 200 and contain an authentication token.</p>
     *
     * @return authentication token returned by the API
     * @throws AssertionError if the API response does not return HTTP 200
     * @throws IllegalStateException if the API response does not contain
     *                                a valid authentication token
     */
    public String generateToken() {

        AuthRequest authRequest = new AuthRequest(
            Config.getUsername(),
            Config.getPassword());

        Response response = given()
            .spec(RequestSpecFactory.getRequestSpec())
            .body(authRequest)
            .when()
            .post(AUTH_ENDPOINT)
            .then()
            .statusCode(200)
            .extract()
            .response();

        AuthResponse authResponse = response.as(AuthResponse.class);

        String token = authResponse.getToken();

        if (token == null || token.isBlank()) {
            throw new IllegalStateException(
                "Authentication response did not contain a valid token");
        }

        return token;
    }
}
