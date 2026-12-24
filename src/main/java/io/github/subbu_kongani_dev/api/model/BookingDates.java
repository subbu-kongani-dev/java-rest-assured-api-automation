
package io.github.subbu_kongani_dev.api.model;

/**
 * Represents the check-in and check-out dates of a booking.
 *
 * <p>This model is nested inside the {@link Booking} request
 * and response payloads.</p>
 *
 * <p>Dates are represented as strings in the format
 * {@code yyyy-MM-dd}, as expected by the Restful Booker API.</p>
 */
public class BookingDates {

    /** Booking check-in date. */
    private String checkin;

    /** Booking check-out date. */
    private String checkout;

    /**
     * Creates an empty booking dates object.
     *
     * <p>Used by Jackson during JSON deserialization.</p>
     */
    public BookingDates() {
    }

    /**
     * Creates booking dates with the supplied check-in
     * and check-out dates.
     *
     * @param checkin  booking check-in date in yyyy-MM-dd format
     * @param checkout booking check-out date in yyyy-MM-dd format
     */
    public BookingDates(String checkin, String checkout) {
        this.checkin = checkin;
        this.checkout = checkout;
    }

    /**
     * Returns the booking check-in date.
     *
     * @return check-in date
     */
    public String getCheckin() {
        return checkin;
    }

    /**
     * Sets the booking check-in date.
     *
     * @param checkin check-in date in yyyy-MM-dd format
     */
    public void setCheckin(String checkin) {
        this.checkin = checkin;
    }

    /**
     * Returns the booking check-out date.
     *
     * @return check-out date
     */
    public String getCheckout() {
        return checkout;
    }

    /**
     * Sets the booking check-out date.
     *
     * @param checkout check-out date in yyyy-MM-dd format
     */
    public void setCheckout(String checkout) {
        this.checkout = checkout;
    }
}
