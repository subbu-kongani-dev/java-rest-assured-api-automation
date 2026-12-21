package io.github.subbu_kongani_dev.api.base;

// TestNG imports
import org.testng.annotations.BeforeClass;

// Project imports
import io.github.subbu_kongani_dev.api.client.AuthClient;
import io.github.subbu_kongani_dev.api.client.BookingClient;

public class BaseApiTest {

    protected AuthClient authClient;
    protected BookingClient bookingClient;

    protected String authToken;

    @BeforeClass(alwaysRun = true)
    public void setUp() {

        // Initialize API clients
        authClient = new AuthClient();
        bookingClient = new BookingClient();

        // Generate authentication token
        authToken = authClient.generateToken();
    }
}
