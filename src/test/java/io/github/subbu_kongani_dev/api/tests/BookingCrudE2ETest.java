
package io.github.subbu_kongani_dev.api.tests;

// Java imports
import java.time.LocalDate;
import java.util.Map;

// Rest Assured imports
import io.restassured.response.Response;

// TestNG imports
import org.testng.Assert;
import org.testng.annotations.Test;

// Project imports
import io.github.subbu_kongani_dev.api.base.BaseApiTest;
import io.github.subbu_kongani_dev.api.model.Booking;
import io.github.subbu_kongani_dev.api.model.BookingDates;
import io.github.subbu_kongani_dev.api.model.CreateBookingResponse;

public class BookingCrudE2ETest extends BaseApiTest {

    @Test(description = "Verify complete booking CRUD lifecycle")
    public void testBookingCrudLifecycle() {

        int bookingId = 0;
        boolean bookingDeleted = false;

        try {

            // ====================================
            // 1. PREPARE BOOKING TEST DATA
            // ====================================

            Booking booking = new Booking(
                "Subramanyam",
                "Kongani",
                2000,
                true,
                new BookingDates(
                    LocalDate.now()
                        .plusDays(1)
                        .toString(),
                    LocalDate.now()
                        .plusDays(5)
                        .toString()),
                "Breakfast");

            // ====================================
            // 2. CREATE BOOKING - POST
            // ====================================

            Response createResponse = bookingClient.createBooking(booking);

            createResponse.then()
                .statusCode(200);

            CreateBookingResponse createdBooking = createResponse.as(CreateBookingResponse.class);

            bookingId = createdBooking.getBookingId();

            Assert.assertTrue(
                bookingId > 0,
                "Expected booking ID to be greater than 0, but found: " + bookingId);

            Assert.assertEquals(
                createdBooking.getBooking()
                    .getFirstName(),
                "Subramanyam",
                "Expected first name to be <Subramanyam> but found <"
                        + createdBooking.getBooking()
                            .getFirstName()
                        + ">");

            System.out.println("Created Booking ID: " + bookingId);

            // ========================================
            // 3. GET BOOKING
            // ========================================

            Response getBookingResponse = bookingClient.getBooking(bookingId);

            getBookingResponse.then()
                .statusCode(200);

            Booking retrievedBooking = getBookingResponse.as(Booking.class);

            Assert.assertEquals(
                retrievedBooking.getFirstName(),
                "Subramanyam",
                "Expected first name to be <Subramanyam> but found <"
                        + retrievedBooking.getFirstName() + ">");

            Assert.assertEquals(
                retrievedBooking.getLastName(),
                "Kongani",
                "Expected last name to be <Kongani> but found <"
                        + retrievedBooking.getLastName() + ">");

            // ==================================
            // 4. UPDATE BOOKING - PUT
            // ==================================

            Booking updatedBooking = new Booking(
                "Subramanian",
                "Aryan",
                2500,
                true,
                new BookingDates(
                    LocalDate.now()
                        .plusDays(3)
                        .toString(),
                    LocalDate.now()
                        .plusDays(8)
                        .toString()),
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
                "Expected first name to be <Subramanian> but found <"
                        + updatedResponse.getFirstName() + ">");

            Assert.assertEquals(
                updatedResponse.getTotalPrice(),
                2500,
                "Expected total price to be <2500> but found <"
                        + updatedResponse.getTotalPrice() + ">");

            // ===============================
            // 5. PARTIAL UPDATE - PATCH
            // ===============================

            Map<String, Object> partialUpdates = Map.of(
                "firstname", "David",
                "totalprice", 2900);

            Response partialUpdateResponse = bookingClient.paratialUpdateBooking(
                bookingId,
                partialUpdates,
                authToken);

            partialUpdateResponse.then()
                .statusCode(200);

            Booking partiallyUpdatedBooking = partialUpdateResponse.as(Booking.class);

            Assert.assertEquals(
                partiallyUpdatedBooking.getFirstName(),
                "David",
                "Expected first name to be <David> but found <"
                        + partiallyUpdatedBooking.getFirstName() + ">");

            Assert.assertEquals(
                partiallyUpdatedBooking.getTotalPrice(),
                2900,
                "Expected total price to be <2900> but found <"
                        + partiallyUpdatedBooking.getTotalPrice() + ">");

            // ================================
            // 6. DELETE BOOKING
            // ================================

            Response deleteResponse = bookingClient.deleteBooking(
                bookingId,
                authToken);

            deleteResponse.then()
                .statusCode(201);

            bookingDeleted = true;

            // ===============================
            // 7. VERIFY DELETED BOOKING
            // ===============================

            Response deletedBookingResponse = bookingClient.getBooking(bookingId);

            deletedBookingResponse.then()
                .statusCode(404);

            System.out.println(
                "Booking CRUD lifecycle completed successfully. ID: " + bookingId);

        } finally {

            // Cleanup if the test fails before deletion

            if (bookingId > 0 && !bookingDeleted) {

                try {
                    bookingClient.deleteBooking(bookingId, authToken);

                    System.out.println(
                        "Cleanup attempted for booking ID: " + bookingId);

                } catch (Exception exception) {

                    System.err.println(
                        "Booking cleanup failed for ID: " + bookingId);

                    exception.printStackTrace();
                }
            }
        }
    }
}
