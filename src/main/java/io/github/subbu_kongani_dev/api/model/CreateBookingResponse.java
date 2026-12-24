
package io.github.subbu_kongani_dev.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents the response returned after successfully creating
 * a booking through the Restful Booker API.
 *
 * <p>The response contains the generated booking identifier
 * and the booking details submitted to the API.</p>
 */
public class CreateBookingResponse {

    /** Unique identifier generated for the created booking. */
    @JsonProperty("bookingid")
    private int bookingId;

    /** Booking details returned by the API. */
    @JsonProperty("booking")
    private Booking booking;

    /**
     * Creates an empty booking creation response.
     *
     * <p>Used by Jackson during JSON deserialization.</p>
     */
    public CreateBookingResponse() {
    }

    /**
     * Returns the generated booking identifier.
     *
     * @return unique booking identifier
     */
    public int getBookingId() {
        return bookingId;
    }

    /**
     * Sets the generated booking identifier.
     *
     * @param bookingId unique booking identifier
     */
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    /**
     * Returns the booking details from the API response.
     *
     * @return booking details
     */
    public Booking getBooking() {
        return booking;
    }

    /**
     * Sets the booking details.
     *
     * @param booking booking details returned by the API
     */
    public void setBooking(Booking booking) {
        this.booking = booking;
    }
}
