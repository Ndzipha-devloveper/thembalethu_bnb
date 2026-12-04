package com.ungasokoli.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class CreateEnquiryRequest {
    //Create enquiries
    private String guestName;
    private String contactNum;
    private LocalDate checkInDate;
    private LocalTime arrivalTime;
    private int duration;


    // Constructor
    public CreateEnquiryRequest(String guestName, String contactNum, LocalDate checkInDate, LocalTime arrivalTime, int duration){
        this.guestName = guestName;
        this.contactNum = contactNum;
        this.checkInDate = checkInDate;
        this.arrivalTime = arrivalTime;
        this.duration = duration;

    }

    // Getters

    public String getGuestName(){
        return guestName;
    }
    public String getContactNum(){
        return contactNum;
    }

    public LocalDate getCheckInDate(){
        return checkInDate;
    }

    public int getDuration(){
        return duration;
    }

}
