
package com.ungasokoli.model;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Represents a booking enquiry submitted by a guest
 * for Thembalethu BnB.
 *
 * Stores guest details, contact information, check-in
 * date, arrival time and booking duration.
 */
public class BookingEnquiry {

    // Attributes
    private String guestName;
    private String contactNum;
    private LocalTime arrivalTime;
    private int duration;
    private LocalDate checkInDate;

    /**
     * Constructs a new BookingEnquiry.
     *
     * All supplied values are validated before being stored.
     *
     * @param guestName   the full name of the guest
     * @param contactNum  the South African mobile number
     * @param arrivalTime the expected arrival time
     * @param duration    the booking duration
     * @param checkInDate the requested check-in date
     *
     * @throws IllegalArgumentException if any supplied value is invalid
     */
    public BookingEnquiry(String guestName, String contactNum,
                          LocalTime arrivalTime,
                          int duration, LocalDate checkInDate) {

        validateName(guestName);
        validateContactNum(contactNum);
        validateArrivalTime(arrivalTime);
        validateDuration(duration);
        validateDate(checkInDate);
    }

    /**
     * Returns the guest's full name.
     *
     * @return guest name
     */
    public String getGuestName() {
        return guestName;
    }

    /**
     * Validates the guest's name.
     *
     * Names must contain letters and spaces only.
     * Leading and trailing whitespace is removed.
     *
     * @param guestName the name supplied by the guest
     * @throws IllegalArgumentException if the name is invalid
     */
    public void validateName(String guestName) {

        if (guestName == null || guestName.isBlank()) {
            throw new IllegalArgumentException(
                    "Guest name cannot be blank");
        }

        guestName = guestName.trim();

        if (!guestName.matches("[a-zA-Z]+( [a-zA-Z]+)*")) {
            throw new IllegalArgumentException(
                    "Invalid guest name");
        }

        this.guestName = guestName;
    }

    /**
     * Returns the guest's contact number.
     *
     * @return contact number
     */
    public String getContactNum() {
        return contactNum;
    }

    /**
     * Validates a South African mobile number.
     *
     * Accepts international format beginning with +27.
     * The number must contain a valid mobile prefix
     * followed by eight additional digits.
     *
     * @param contactNum the guest's contact number
     * @throws IllegalArgumentException if the number is invalid
     */
    public void validateContactNum(String contactNum) {

        if (contactNum == null || contactNum.isBlank()) {
            throw new IllegalArgumentException(
                    "Contact number cannot be blank");
        }

        if (!contactNum.matches("\\+27[6-8][0-9]{8}")) {
            throw new IllegalArgumentException(
                    "Invalid South African mobile number");
        }

        this.contactNum = contactNum;
    }

    /**
     * Returns the expected arrival time.
     *
     * @return arrival time
     */
    public LocalTime getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Validates the guest's expected arrival time.
     *
     * Check-in is permitted between 06:00 and 22:00.
     *
     * @param arrivalTime the expected arrival time
     * @throws IllegalArgumentException if the time is invalid
     */
    public void validateArrivalTime(LocalTime arrivalTime) {

        if (arrivalTime == null) {
            throw new IllegalArgumentException(
                    "Arrival time cannot be null");
        }

        LocalTime openingTime = LocalTime.of(6, 0);
        LocalTime closingTime = LocalTime.of(22, 0);

        if (arrivalTime.isBefore(openingTime)
                || arrivalTime.isAfter(closingTime)) {

            throw new IllegalArgumentException(
                    "Check-in must be between 06:00 and 22:00");
        }

        this.arrivalTime = arrivalTime;
    }

    /**
     * Returns the check-in date.
     *
     * @return check-in date
     */
    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    /**
     * Validates the requested check-in date.
     *
     * Guests cannot book dates in the past.
     *
     * @param checkInDate the requested check-in date
     * @throws IllegalArgumentException if the date is invalid
     */
    public void validateDate(LocalDate checkInDate) {

        if (checkInDate == null) {
            throw new IllegalArgumentException(
                    "Check-in date cannot be null");
        }

        LocalDate currentDate = LocalDate.now();

        if (checkInDate.isBefore(currentDate)) {
            throw new IllegalArgumentException(
                    "You cannot book for dates in the past");
        }

        this.checkInDate = checkInDate;
    }

    /**
     * Returns the booking duration.
     *
     * @return duration
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Validates and updates the booking duration.
     *
     * Duration must be greater than zero.
     *
     * @param duration the requested booking duration
     * @throws IllegalArgumentException if duration is invalid
     */
    public void validateDuration(int duration) {

        if (duration <= 0) {
            throw new IllegalArgumentException(
                    "Duration must be greater than zero");
        }

        this.duration = duration;
    }

    /**
     * Updates the booking duration after validation.
     *
     * @param duration the new booking duration
     */
    public void setDuration(int duration) {
        validateDuration(duration);
    }
}
