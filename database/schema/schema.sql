CREATE TABLE IF NOT EXISTS booking_enquiries (
    id BIGINT UNSIGNED NOT NULL AUTO_INCREMENT,
    guest_name VARCHAR(100) NOT NULL,
    contact_num VARCHAR(30) NOT NULL,
    check_in DATE NOT NULL,
    arrival_time TIME NOT NULL,
    duration INT UNSIGNED NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    PRIMARY KEY (id),
    CONSTRAINT chk_booking_enquiries_status
        CHECK (status IN ('PENDING', 'CONFIRMED', 'REJECTED', 'CANCELLED')),
    CONSTRAINT chk_booking_enquiries_duration
        CHECK (duration > 0)
);
