package com.beasthr10.lldproject3.models;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Booking extends BaseModel{
    @Enumerated(EnumType.ORDINAL)
    private BookingStatus bookingStatus;

    @ManyToOne
    private User userCreatedBy;

    private Date bookingCreatedAt;
    private Double totalAmount;

    @ManyToOne
    private Show show;

    @OneToMany
    private List<ShowSeat> bookedSeats;

    @OneToOne
    private Payment payment;
}
