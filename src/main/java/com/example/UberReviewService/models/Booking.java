package com.example.UberReviewService.models;


import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Booking extends  BaseModel {

   @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.REMOVE} ,fetch = FetchType.LAZY) // we have defined 1:1 relationship between  booking and review;
    private Review review ;

    @Enumerated(value = EnumType.STRING)
    private BookingStatus bookingStatus;

    @Temporal(value = TemporalType.TIMESTAMP)
    private Date startTime;


    @Temporal(value = TemporalType.TIMESTAMP)
    private  Date endTime;

    private  Long totalDistance;

    @ManyToOne(fetch = FetchType.LAZY)
    private Driver driver;

    @ManyToOne(fetch = FetchType.LAZY)
    private  Passenger passenger;
}
