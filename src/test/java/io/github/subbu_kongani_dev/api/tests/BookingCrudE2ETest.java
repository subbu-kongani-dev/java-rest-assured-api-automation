
package io.github.subbu_kongani_dev.api.tests;

import java.time.LocalDate;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.subbu_kongani_dev.api.base.BaseApiTest;
import io.github.subbu_kongani_dev.api.model.Booking;
import io.github.subbu_kongani_dev.api.model.BookingDates;
import io.github.subbu_kongani_dev.api.model.CreateBookingResponse;
import io.restassured.response.Response;

/**
 * End-to-end tests covering the booking CRUD lifecycle.
 *
 * <p>This test validates the complete booking workflow supported
 * by the Restful Booker API:</p>
 *
 * <ol>
 *     <li>Create a booking using POST.</li>
 *     <li>Retrieve the booking using GET.</li>
 *     <li>Replace booking details using PUT.</li>
 *     <li>Partially update booking details using PATCH.</li>
 *     <li>Delete the booking using DELETE.</li>
 *     <li>Verify that the deleted booking is no longer available.</li>
 * </ol>
 *
 * <p>The test extends {@link BaseApiTest} to reuse API clients
 * and authentication initialization.</p>
 *
 * <p>Cleanup is performed in a finally block to avoid leaving
 * test-created bookings behind when an earlier operation fails.</p>
 */
public class BookingCrudE2ETest extends BaseApiTest {

    /**
     * Verifies the complete booking CRUD lifecycle.
     *
     * <p>Each operation uses the booking created during the test.
     * The test therefore executes the operations sequentially
     * within one test method.</p>
     *
     * @throws AssertionError if an API response or booking detail
     *                        does not match the expected result
     */
    @Test(description = "Verify complete booking CRUD lifecycle")
    public void testBookingCrudLifecycle() {

        int bookingId = 0;
        boolean bookingDeleted = false;

        try {

            // 1. Prepare booking test data
            Booking booking = createBookingTestData(
                "Subramanyam",
                "Kongani",
                2000,
                true,
                1,
                5,
                "Breakfast");

            // 2. Create booking - POST
            Response createResponse = bookingClient.createBooking(booking);

            createResponse.then()
                .statusCode(200);

            CreateBookingResponse createdBooking = createResponse.as(CreateBookingResponse.class);

            bookingId = createdBooking.getBookingId();

            Assert.assertTrue(
                bookingId > 0,
                "Expected booking ID to be greater than zero");

            Assert.assertNotNull(
                createdBooking.getBooking(),
                "Created booking response must contain booking details");

            Assert.assertEquals(
                createdBooking.getBooking()
                    .getFirstName(),
                "Subramanyam",
                "Created booking first name does not match");

            System.out.println("Created Booking ID: " + bookingId);

            // 3. Retrieve booking - GET
            Response getBookingResponse = bookingClient.getBooking(bookingId);

            getBookingResponse.then()
                .statusCode(200);

            Booking retrievedBooking = getBookingResponse.as(Booking.class);

            Assert.assertEquals(
                retrievedBooking.getFirstName(),
                "Subramanyam",
                "Retrieved booking first name does not match");

            Assert.assertEquals(
                retrievedBooking.getLastName(),
                "Kongani",
                "Retrieved booking last name does not match");

            // 4. Replace booking details - PUT
            Booking updatedBooking = createBookingTestData(
                "Subramanian",
                "Aryan",
                2500,
                true,
                3,
                8,
                "Lunch");

            Response updateResponse = bookingClient.updateBooking(
                bookingId,
                updatedBooking,
                authToken);

            updateResponse.then()
                .statusCode(200);

            Booking updatedResponse = updateResponse.as(Booking.class);

            Assert.assertEquals(
                updatedResponse.getFirstName(),
                "Subramanian",
                "Updated booking first name does not match");

            Assert.assertEquals(
                updatedResponse.getTotalPrice(),
                2500,
                "Updated booking total price does not match");

            // 5. Partially update booking - PATCH
            Map<String, Object> partialUpdates = Map.of(
                "firstname", "David",
                "totalprice", 2900);

            Response partialUpdateResponse = bookingClient.partialUpdateBooking(
                bookingId,
                partialUpdates,
                authToken);

            partialUpdateResponse.then()
                .statusCode(200);

            Booking partiallyUpdatedBooking = partialUpdateResponse.as(Booking.class);

            Assert.assertEquals(
                partiallyUpdatedBooking.getFirstName(),
                "David",
                "Partially updated booking first name does not match");

            Assert.assertEquals(
                partiallyUpdatedBooking.getTotalPrice(),
                2900,
                "Partially updated booking total price does not match");

            // 6. Delete booking - DELETE
            Response deleteResponse = bookingClient.deleteBooking(
                bookingId,
                authToken);

            deleteResponse.then()
                .statusCode(201);

            bookingDeleted = true;

            // 7. Verify deleted booking - GET
            Response deletedBookingResponse = bookingClient.getBooking(bookingId);

            deletedBookingResponse.then()
                .statusCode(404);

            System.out.println(
                "Booking CRUD lifecycle completed successfully. ID: "
                        + bookingId);

        } finally {

            cleanupBooking(bookingId, bookingDeleted);
        }
    }

    /**
     * Creates booking test data with dynamically generated dates.
     *
     * <p>The check-in and check-out dates are calculated relative
     * to the current date.</p>
     *
     * @param firstName      guest first name
     * @param lastName       guest last name
     * @param totalPrice     total booking price
     * @param depositPaid    whether the deposit has been paid
     * @param checkInOffset  number of days from today for check-in
     * @param checkOutOffset number of days from today for check-out
     * @param additionalNeeds additional booking requirements
     * @return booking object containing the supplied test data
     */
    private Booking createBookingTestData(
        String firstName,
        String lastName,
        int totalPrice,
        boolean depositPaid,
        int checkInOffset,
        int checkOutOffset,
        String additionalNeeds) {

        LocalDate today = LocalDate.now();

        BookingDates bookingDates = new BookingDates(
            today.plusDays(checkInOffset)
                .toString(),
            today.plusDays(checkOutOffset)
                .toString());

        return new Booking(
            firstName,
            lastName,
            totalPrice,
            depositPaid,
            bookingDates,
            additionalNeeds);
    }

    /**
     * Attempts to delete the test-created booking when it has not
     * already been deleted successfully.
     *
     * <p>This method is invoked from the test's finally block.
     * Cleanup failures are reported to standard error without
     * replacing an exception or assertion failure from the main test.</p>
     *
     * @param bookingId      identifier of the test-created booking
     * @param bookingDeleted indicates whether the booking was already deleted
     */
    private void cleanupBooking(int bookingId, boolean bookingDeleted) {

        if (bookingId <= 0 || bookingDeleted) {
            return;
        }

        try {

            Response cleanupResponse = bookingClient.deleteBooking(bookingId, authToken);

            cleanupResponse.then()
                .statusCode(201);

            System.out.println(
                "Cleanup completed successfully for booking ID: "
                        + bookingId);

        } catch (Exception exception) {

            System.err.println(
                "Booking cleanup failed for ID: " + bookingId);

            exception.printStackTrace(System.err);
        }
    }
}
