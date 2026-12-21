package io.github.subbu_kongani_dev.api.client;

// Java imports
import java.util.Map;

// Rest Assured imports
import static io.restassured.RestAssured.given;
import io.restassured.response.Response;

// Project imports
import io.github.subbu_kongani_dev.api.model.Booking;
import io.github.subbu_kongani_dev.api.spec.RequestSpecFactory;

public class BookingClient {

    private static final String BOOKING_ENDPOINT = "/booking";
    private static final String BOOKING_ID_ENDPOINT = "/booking/{bookingId}";

    /**
     * Creates a new booking
     * 
     * @param booking booking request payload
     * @return booking API response
     */
    public Response createBooking(Booking booking) {

        return given().spec(RequestSpecFactory.getRequestSpec())
            .body(booking)
            .when()
            .post(BOOKING_ENDPOINT);
    }

    /**
     * Retrieves a booking by ID.
     * 
     * @param bookingId booking ID
     * @return API response
     */
    public Response getBooking(int bookingId) {

        return given().spec(RequestSpecFactory.getRequestSpec())
            .pathParam("bookingId", bookingId)
            .when()
            .get(BOOKING_ID_ENDPOINT);
    }

    /**
     * Updates an entire booking.
     * 
     * @param bookingId booking ID to update
     * @param booking   updated booking details
     * @param token     authentication token
     * @return API response
     */
    public Response updateBooking(int bookingId, Booking booking, String token) {
        return given().spec(RequestSpecFactory.getRequestSpec())
            .cookie("token", token)
            .pathParam("bookingId", bookingId)
            .body(booking)
            .when()
            .put(BOOKING_ID_ENDPOINT);
    }

    /**
     * Partially updates a booking
     * 
     * @param bookingId booking ID to update
     * @param updates   fields to update
     * @param token     authentication token
     * @return API response
     */
    public Response paratialUpdateBooking(int bookingId, Map<String, Object> updates, String token) {
        return given().spec(RequestSpecFactory.getRequestSpec())
            .cookie("token", token)
            .pathParam("bookingId", bookingId)
            .body(updates)
            .when()
            .patch(BOOKING_ID_ENDPOINT);
    }

    /**
     * Deletes a booking
     * 
     * @param bookingId booking ID to delete
     * @param token authentication token
     * @return API response
     */
    public Response deleteBooking(int bookingId, String token) {
        return given().spec(RequestSpecFactory.getRequestSpec())
            .cookie("token", token)
            .pathParam("bookingId", bookingId)
            .when()
            .delete(BOOKING_ID_ENDPOINT);
    }

}
