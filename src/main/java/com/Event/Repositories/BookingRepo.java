package com.Event.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Event.Entities.Booking;

@Repository
public interface BookingRepo extends JpaRepository<Booking, Long>{

}
