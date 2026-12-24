
package io.github.subbu_kongani_dev.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a booking entity in the Restful Booker API.
 *
 * <p>This model is used to construct booking request payloads
 * and deserialize booking response payloads.</p>
 *
 * <p>The model contains guest information, booking price,
 * deposit status, booking dates, and additional requirements.</p>
 */
public class Booking {

    /** First name of the guest. */
    @JsonProperty("firstname")
    private String firstName;

    /** Last name of the guest. */
    @JsonProperty("lastname")
    private String lastName;

    /** Total booking price. */
    @JsonProperty("totalprice")
    private int totalPrice;

    /** Indicates whether the deposit has been paid. */
    @JsonProperty("depositpaid")
    private boolean depositPaid;

    /** Check-in and check-out dates associated with the booking. */
    @JsonProperty("bookingdates")
    private BookingDates bookingDates;

    /** Additional requirements or preferences for the booking. */
    @JsonProperty("additionalneeds")
    private String additionalNeeds;

    /**
     * Creates an empty booking object.
     *
     * <p>Used by Jackson during JSON deserialization.</p>
     */
    public Booking() {
    }

    /**
     * Creates a booking with the supplied booking information.
     *
     * @param firstName      guest first name
     * @param lastName       guest last name
     * @param totalPrice     total booking price
     * @param depositPaid    whether the deposit has been paid
     * @param bookingDates   booking check-in and check-out dates
     * @param additionalNeeds additional guest requirements
     */
    public Booking(
        String firstName,
        String lastName,
        int totalPrice,
        boolean depositPaid,
        BookingDates bookingDates,
        String additionalNeeds) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.totalPrice = totalPrice;
        this.depositPaid = depositPaid;
        this.bookingDates = bookingDates;
        this.additionalNeeds = additionalNeeds;
    }

    /**
     * Returns the guest first name.
     *
     * @return guest first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the guest first name.
     *
     * @param firstName guest first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Returns the guest last name.
     *
     * @return guest last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the guest last name.
     *
     * @param lastName guest last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Returns the total booking price.
     *
     * @return total booking price
     */
    public int getTotalPrice() {
        return totalPrice;
    }

    /**
     * Sets the total booking price.
     *
     * @param totalPrice total booking price
     */
    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    /**
     * Indicates whether the booking deposit has been paid.
     *
     * @return {@code true} if the deposit has been paid;
     *         {@code false} otherwise
     */
    public boolean isDepositPaid() {
        return depositPaid;
    }

    /**
     * Sets the booking deposit payment status.
     *
     * @param depositPaid {@code true} if the deposit has been paid;
     *                    {@code false} otherwise
     */
    public void setDepositPaid(boolean depositPaid) {
        this.depositPaid = depositPaid;
    }

    /**
     * Returns the booking dates.
     *
     * @return booking dates containing check-in and check-out details
     */
    public BookingDates getBookingDates() {
        return bookingDates;
    }

    /**
     * Sets the booking dates.
     *
     * @param bookingDates booking check-in and check-out details
     */
    public void setBookingDates(BookingDates bookingDates) {
        this.bookingDates = bookingDates;
    }

    /**
     * Returns the additional booking requirements.
     *
     * @return additional booking requirements
     */
    public String getAdditionalNeeds() {
        return additionalNeeds;
    }

    /**
     * Sets the additional booking requirements.
     *
     * @param additionalNeeds additional booking requirements
     */
    public void setAdditionalNeeds(String additionalNeeds) {
        this.additionalNeeds = additionalNeeds;
    }
}
