package com.beasthr10.lldproject3.controller;

import com.beasthr10.lldproject3.dto.BookingResponseDTO;
import com.beasthr10.lldproject3.dto.CreateBookingRequestDTO;
import com.beasthr10.lldproject3.dto.UpdateBookingRequestDTO;
import com.beasthr10.lldproject3.service.BookingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookingController {
    private BookingServiceImpl bookingServiceImpl;


    public BookingController(BookingServiceImpl bookingServiceImpl) {
        this.bookingServiceImpl = bookingServiceImpl;
    }

    @GetMapping("/bookings")
     public BookingResponseDTO getAllBookings(){
        return null;
     }

     @PostMapping("/bookings")
     public BookingResponseDTO createBooking(@RequestBody CreateBookingRequestDTO createBookingRequestDTO){
        //validate the request DTO
         //pass the value to service layer
         //fetch the booking created by service
         //return the respose
        return null;
     }

     @PutMapping("/bookings")
    public BookingResponseDTO updateBooking(@RequestBody UpdateBookingRequestDTO updateBookingRequestDTO){

        return null;

     }



}
