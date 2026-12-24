
package io.github.subbu_kongani_dev.api.base;

import org.testng.annotations.BeforeClass;

import io.github.subbu_kongani_dev.api.client.AuthClient;
import io.github.subbu_kongani_dev.api.client.BookingClient;

/**
 * Base test class providing common initialization for API test classes.
 *
 * <p>This class initializes reusable API clients and generates an
 * authentication token before the test methods in the inheriting
 * test class are executed.</p>
 *
 * <p>Test classes can extend this class to reuse the common API
 * setup without duplicating authentication and client initialization.</p>
 */
public class BaseApiTest {

    /** Client responsible for API authentication operations. */
    protected AuthClient authClient;

    /** Client responsible for booking API operations. */
    protected BookingClient bookingClient;

    /** Authentication token used for secured API operations. */
    protected String authToken;

    /**
     * Initializes API clients and generates an authentication token.
     *
     * <p>This method executes once before the test methods in each
     * inheriting TestNG test class.</p>
     *
     * @throws IllegalStateException if authentication does not return
     *                               a valid token
     */
    @BeforeClass(alwaysRun = true)
    public void setUp() {

        authClient = new AuthClient();
        bookingClient = new BookingClient();

        authToken = authClient.generateToken();

        if (authToken == null || authToken.isBlank()) {
            throw new IllegalStateException(
                "API test initialization failed: authentication token is missing");
        }
    }
}
