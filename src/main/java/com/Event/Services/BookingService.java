package com.Event.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.Event.Dto.BookingDto;
import com.Event.Dto.UsersMessageDto;
import com.Event.Entities.Booking;
import com.Event.Entities.UsersMessage;
import com.Event.Repositories.BookingRepo;
import com.Event.Repositories.UsersMessagesRepo;

@Service
public class BookingService {

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private UsersMessagesRepo usersMessageRepo;

    public Boolean booking(BookingDto bookingDto) {

        Booking booking = Booking.builder()
            .name(bookingDto.getName())
            .contact(bookingDto.getContact())
            .date(bookingDto.getDate())
            .days(bookingDto.getDays())
            .location(bookingDto.getLocation())
            .eventType(bookingDto.getEventType())
            .otherEventType(bookingDto.getOtherEventType())
            .additional(bookingDto.getAdditional())
            .status("Pending")
            .build();

        Booking booking2 = bookingRepo.save(booking);

        if (ObjectUtils.isEmpty(booking2)) {
            return false;
        } else {
            return true;
        }
    }

    public List<Booking> getAllBooking() {
        return bookingRepo.findAll(Sort.by(Direction.DESC, "id"));
    }

    public Boolean getStatusAcceptById(Long id) {
        Booking booking = bookingRepo.findById(id).orElseThrow();
        booking.setStatus("Accept");
        Booking booking2 = bookingRepo.save(booking);
        if (ObjectUtils.isEmpty(booking2)) {
            return false;
        } else {
            return true;
        }

    }

    public Boolean getStatusRejectById(Long id) {
        Booking booking = bookingRepo.findById(id).orElseThrow();
        booking.setStatus("Reject");
        Booking booking2 = bookingRepo.save(booking);
        if (ObjectUtils.isEmpty(booking2)) {
            return false;
        } else {
            return true;
        }

    }

    // ================ Message ===================

    public Boolean saveMessage(UsersMessageDto usersMessageDto) {

        UsersMessage usersMessage = UsersMessage.builder()
            .name(usersMessageDto.getName())
            .contact(usersMessageDto.getContact())
            .message(usersMessageDto.getMessage())
            .build();

        UsersMessage usersMessage2 = usersMessageRepo.save(usersMessage);
        if (ObjectUtils.isEmpty(usersMessage2)) {
            return false;
        } else {
            return true;
        }
    }

    public List<UsersMessage> getAllMessage() {
        return usersMessageRepo.findAll(Sort.by(Direction.DESC,"id"));
    }
}
