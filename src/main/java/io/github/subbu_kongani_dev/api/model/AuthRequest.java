
package io.github.subbu_kongani_dev.api.model;

/**
 * Represents the authentication request payload sent to the API.
 *
 * <p>The request contains the username and password required
 * to generate an authentication token.</p>
 */
public class AuthRequest {

    /** Username used for API authentication. */
    private String username;

    /** Password used for API authentication. */
    private String password;

    /**
     * Creates an empty authentication request.
     *
     * <p>Required by Jackson for object deserialization and
     * serialization workflows.</p>
     */
    public AuthRequest() {
    }

    /**
     * Creates an authentication request with the supplied credentials.
     *
     * @param username API authentication username
     * @param password API authentication password
     */
    public AuthRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Returns the authentication username.
     *
     * @return authentication username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the authentication username.
     *
     * @param username authentication username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Returns the authentication password.
     *
     * @return authentication password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the authentication password.
     *
     * @param password authentication password
     */
    public void setPassword(String password) {
        this.password = password;
    }
}
