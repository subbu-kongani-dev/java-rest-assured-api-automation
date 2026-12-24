
package io.github.subbu_kongani_dev.api.client;

import java.util.Map;

import io.github.subbu_kongani_dev.api.model.Booking;
import io.github.subbu_kongani_dev.api.spec.RequestSpecFactory;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

/**
 * Client responsible for performing booking-related API operations.
 *
 * <p>This client provides methods to create, retrieve, update,
 * partially update, and delete bookings using the Restful Booker API.</p>
 *
 * <p>All requests use the centralized request specification provided
 * by {@link RequestSpecFactory} to ensure consistent HTTP configuration.</p>
 *
 * <p>Authenticated operations use the API authentication token
 * through the {@code token} cookie.</p>
 */
public class BookingClient {

    /** Endpoint used for booking collection operations. */
    private static final String BOOKING_ENDPOINT = "/booking";

    /** Endpoint used for individual booking operations. */
    private static final String BOOKING_ID_ENDPOINT = "/booking/{bookingId}";

    /**
     * Creates a new booking using the supplied booking details.
     *
     * <p>This operation sends a POST request to the booking collection
     * endpoint. The API response contains the generated booking identifier
     * and the booking details returned by the service.</p>
     *
     * @param booking booking details to submit; must not be null
     * @return HTTP response returned by the booking service
     * @throws IllegalArgumentException if the booking payload is null
     */
    public Response createBooking(Booking booking) {

        validateBooking(booking);

        return given()
            .spec(RequestSpecFactory.getRequestSpec())
            .body(booking)
            .when()
            .post(BOOKING_ENDPOINT);
    }

    /**
     * Retrieves an existing booking using its unique identifier.
     *
     * <p>This operation sends a GET request to the individual booking
     * endpoint.</p>
     *
     * @param bookingId unique identifier of the booking; must be positive
     * @return HTTP response containing the requested booking details
     * @throws IllegalArgumentException if the booking ID is not positive
     */
    public Response getBooking(int bookingId) {

        validateBookingId(bookingId);

        return given()
            .spec(RequestSpecFactory.getRequestSpec())
            .pathParam("bookingId", bookingId)
            .when()
            .get(BOOKING_ID_ENDPOINT);
    }

    /**
     * Replaces an existing booking with the supplied booking details.
     *
     * <p>This operation sends a PUT request to the individual booking
     * endpoint. Authentication is provided through the token cookie.</p>
     *
     * @param bookingId unique identifier of the booking; must be positive
     * @param booking   replacement booking details; must not be null
     * @param token     authentication token; must not be blank
     * @return HTTP response returned by the booking service
     * @throws IllegalArgumentException if the booking ID is invalid,
     *                                  the booking is null, or the token
     *                                  is blank
     */
    public Response updateBooking(
        int bookingId,
        Booking booking,
        String token) {

        validateBookingId(bookingId);
        validateBooking(booking);
        validateToken(token);

        return given()
            .spec(RequestSpecFactory.getRequestSpec())
            .cookie("token", token)
            .pathParam("bookingId", bookingId)
            .body(booking)
            .when()
            .put(BOOKING_ID_ENDPOINT);
    }

    /**
     * Partially updates an existing booking with the supplied fields.
     *
     * <p>This operation sends a PATCH request to the individual booking
     * endpoint. Only the fields provided in the updates map are submitted
     * for modification. Authentication is provided through the token cookie.</p>
     *
     * @param bookingId unique identifier of the booking; must be positive
     * @param updates   map containing the booking fields to update;
     *                  must not be null or empty
     * @param token     authentication token; must not be blank
     * @return HTTP response returned by the booking service
     * @throws IllegalArgumentException if the booking ID is invalid,
     *                                  the updates map is null or empty,
     *                                  or the token is blank
     */
    public Response partialUpdateBooking(
        int bookingId,
        Map<String, Object> updates,
        String token) {

        validateBookingId(bookingId);
        validateUpdates(updates);
        validateToken(token);

        return given()
            .spec(RequestSpecFactory.getRequestSpec())
            .cookie("token", token)
            .pathParam("bookingId", bookingId)
            .body(updates)
            .when()
            .patch(BOOKING_ID_ENDPOINT);
    }

    /**
     * Deletes an existing booking using its unique identifier.
     *
     * <p>This operation sends a DELETE request to the individual booking
     * endpoint. Authentication is provided through the token cookie.</p>
     *
     * @param bookingId unique identifier of the booking; must be positive
     * @param token     authentication token; must not be blank
     * @return HTTP response returned by the booking service
     * @throws IllegalArgumentException if the booking ID is invalid
     *                                  or the token is blank
     */
    public Response deleteBooking(int bookingId, String token) {

        validateBookingId(bookingId);
        validateToken(token);

        return given()
            .spec(RequestSpecFactory.getRequestSpec())
            .cookie("token", token)
            .pathParam("bookingId", bookingId)
            .when()
            .delete(BOOKING_ID_ENDPOINT);
    }

    /**
     * Validates the supplied booking object.
     *
     * @param booking booking object to validate
     * @throws IllegalArgumentException if the booking is null
     */
    private void validateBooking(Booking booking) {

        if (booking == null) {
            throw new IllegalArgumentException(
                "Booking details must not be null");
        }
    }

    /**
     * Validates the supplied booking identifier.
     *
     * @param bookingId booking identifier to validate
     * @throws IllegalArgumentException if the booking ID is not positive
     */
    private void validateBookingId(int bookingId) {

        if (bookingId <= 0) {
            throw new IllegalArgumentException(
                "Booking ID must be greater than zero");
        }
    }

    /**
     * Validates the supplied authentication token.
     *
     * @param token authentication token to validate
     * @throws IllegalArgumentException if the token is null or blank
     */
    private void validateToken(String token) {

        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException(
                "Authentication token must not be null or blank");
        }
    }

    /**
     * Validates the supplied partial booking updates.
     *
     * @param updates fields and values to update
     * @throws IllegalArgumentException if the updates map is null or empty
     */
    private void validateUpdates(Map<String, Object> updates) {

        if (updates == null || updates.isEmpty()) {
            throw new IllegalArgumentException(
                "Booking updates must not be null or empty");
        }
    }
}
