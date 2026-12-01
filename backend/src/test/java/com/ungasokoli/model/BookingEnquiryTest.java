package com.ungasokoli.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class BookingEnquiryTest {

    @Test
    void createsEnquiryWithValidatedValues() {
        LocalDate checkInDate = LocalDate.now().plusDays(1);
        BookingEnquiry enquiry = new BookingEnquiry(
                "  Jane Doe  ",
                "+27612345678",
                LocalTime.of(6, 0),
                2,
                checkInDate);

        assertEquals("Jane Doe", enquiry.getGuestName());
        assertEquals("+27612345678", enquiry.getContactNum());
        assertEquals(LocalTime.of(6, 0), enquiry.getArrivalTime());
        assertEquals(2, enquiry.getDuration());
        assertEquals(checkInDate, enquiry.getCheckInDate());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "  ", "Jane123", "Jane  Doe"})
    void rejectsInvalidGuestNames(String guestName) {
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry(guestName, "+27612345678",
                        LocalTime.NOON, 1, LocalDate.now()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Jane-Doe", "Jane's", "Jane_Doe", "Jane\tDoe"})
    void rejectsNamesContainingUnsupportedCharacters(String guestName) {
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry(guestName, "+27612345678",
                        LocalTime.NOON, 1, LocalDate.now()));
    }

    @Test
    void acceptsOneLetterAndMultiPartNames() {
        BookingEnquiry singleLetterName = createEnquiry(
                "A", "+27612345678", LocalTime.NOON, 1, LocalDate.now());
        BookingEnquiry multiPartName = createEnquiry(
                "Thembalethu BnB", "+27612345678",
                LocalTime.NOON, 1, LocalDate.now());

        assertEquals("A", singleLetterName.getGuestName());
        assertEquals("Thembalethu BnB", multiPartName.getGuestName());
    }

    @Test
    void trimsLeadingAndTrailingWhitespaceFromNames() {
        BookingEnquiry enquiry = createEnquiry(
                "\t Jane Doe \t", "+27612345678",
                LocalTime.NOON, 1, LocalDate.now());

        assertEquals("Jane Doe", enquiry.getGuestName());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {
            "", "  ", "0821234567", "+27512345678",
            "+2761234567", "+276123456789", "+27612345a8",
            " +27612345678", "+27612345678 "
    })
    void rejectsInvalidContactNumbers(String contactNum) {
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry("Jane Doe", contactNum,
                        LocalTime.NOON, 1, LocalDate.now()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"+27612345678", "+27712345678", "+27812345678"})
    void acceptsEachSupportedSouthAfricanMobilePrefix(String contactNum) {
        BookingEnquiry enquiry = createEnquiry(
                "Jane Doe", contactNum, LocalTime.NOON, 1, LocalDate.now());

        assertEquals(contactNum, enquiry.getContactNum());
    }

    @Test
    void rejectsArrivalTimesOutsideCheckInWindow() {
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry("Jane Doe", "+27612345678",
                        LocalTime.of(5, 59, 59), 1, LocalDate.now()));
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry("Jane Doe", "+27612345678",
                        LocalTime.of(22, 0, 1), 1, LocalDate.now()));
    }

    @Test
    void rejectsNullArrivalTime() {
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry("Jane Doe", "+27612345678",
                        null, 1, LocalDate.now()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"06:00", "22:00"})
    void acceptsBothCheckInTimeBoundaries(String arrivalTime) {
        LocalTime time = LocalTime.parse(arrivalTime);
        BookingEnquiry enquiry = createEnquiry(
                "Jane Doe", "+27612345678", time, 1, LocalDate.now());

        assertEquals(time, enquiry.getArrivalTime());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    void rejectsNonPositiveDuration(int duration) {
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry("Jane Doe", "+27612345678",
                        LocalTime.NOON, duration, LocalDate.now()));
    }

    @Test
    void acceptsMaximumPositiveDuration() {
        BookingEnquiry enquiry = createEnquiry(
                "Jane Doe", "+27612345678", LocalTime.NOON,
                Integer.MAX_VALUE, LocalDate.now());

        assertEquals(Integer.MAX_VALUE, enquiry.getDuration());
    }

    @Test
    void rejectsNullOrPastCheckInDate() {
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry("Jane Doe", "+27612345678",
                        LocalTime.NOON, 1, null));
        assertThrows(IllegalArgumentException.class,
                () -> createEnquiry("Jane Doe", "+27612345678",
                        LocalTime.NOON, 1, LocalDate.now().minusDays(1)));
    }

    @Test
    void acceptsTodayAndFutureCheckInDates() {
        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusDays(365);

        BookingEnquiry todayEnquiry = createEnquiry(
                "Jane Doe", "+27612345678", LocalTime.NOON, 1, today);
        BookingEnquiry futureEnquiry = createEnquiry(
                "Jane Doe", "+27612345678", LocalTime.NOON, 1, futureDate);

        assertEquals(today, todayEnquiry.getCheckInDate());
        assertEquals(futureDate, futureEnquiry.getCheckInDate());
    }

    @Test
    void updatesDurationOnlyWhenValid() {
        BookingEnquiry enquiry = createEnquiry(
                "Jane Doe", "+27612345678", LocalTime.NOON, 1,
                LocalDate.now());

        enquiry.setDuration(3);

        assertEquals(3, enquiry.getDuration());
        assertThrows(IllegalArgumentException.class,
                () -> enquiry.setDuration(0));
        assertEquals(3, enquiry.getDuration());
    }

    @Test
    void failedValidationDoesNotOverwritePreviouslyValidValues() {
        LocalDate checkInDate = LocalDate.now();
        BookingEnquiry enquiry = createEnquiry(
                "Jane Doe", "+27612345678", LocalTime.NOON, 2,
                checkInDate);

        assertThrows(IllegalArgumentException.class,
                () -> enquiry.validateName("Jane123"));
        assertThrows(IllegalArgumentException.class,
                () -> enquiry.validateContactNum("+27512345678"));
        assertThrows(IllegalArgumentException.class,
                () -> enquiry.validateArrivalTime(LocalTime.MIDNIGHT));
        assertThrows(IllegalArgumentException.class,
                () -> enquiry.validateDuration(0));
        assertThrows(IllegalArgumentException.class,
                () -> enquiry.validateDate(LocalDate.now().minusDays(1)));

        assertEquals("Jane Doe", enquiry.getGuestName());
        assertEquals("+27612345678", enquiry.getContactNum());
        assertEquals(LocalTime.NOON, enquiry.getArrivalTime());
        assertEquals(2, enquiry.getDuration());
        assertEquals(checkInDate, enquiry.getCheckInDate());
    }

    private BookingEnquiry createEnquiry(
            String guestName,
            String contactNum,
            LocalTime arrivalTime,
            int duration,
            LocalDate checkInDate) {
        return new BookingEnquiry(
                guestName, contactNum, arrivalTime, duration, checkInDate);
    }
}
