
package io.github.subbu_kongani_dev.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateBookingResponse {

    @JsonProperty("bookingid")
    private int bookingId;

    @JsonProperty("booking")
    private Booking booking;

    // Default constructor
    public CreateBookingResponse() {
    }

    // Getters and setters
    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }
}
