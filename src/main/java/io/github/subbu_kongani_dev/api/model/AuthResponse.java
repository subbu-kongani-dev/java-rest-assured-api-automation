
package io.github.subbu_kongani_dev.api.model;

/**
 * Represents the authentication response returned by the API.
 *
 * <p>The response contains the token generated after successful
 * authentication. The token can be used for subsequent
 * authenticated API operations.</p>
 */
public class AuthResponse {

    /** Authentication token returned by the API. */
    private String token;

    /**
     * Creates an empty authentication response.
     *
     * <p>Used by Jackson when deserializing the API response.</p>
     */
    public AuthResponse() {
    }

    /**
     * Returns the generated authentication token.
     *
     * @return authentication token
     */
    public String getToken() {
        return token;
    }

    /**
     * Sets the authentication token.
     *
     * @param token authentication token returned by the API
     */
    public void setToken(String token) {
        this.token = token;
    }
}
