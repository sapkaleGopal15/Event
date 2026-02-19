package com.Event.Dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingDto {

    @NotBlank(message = "Full name is required")
    @Size(min = 5, max = 50)
    private String name;

    @NotBlank(message = "Mobile number is required")
    @Size(min = 10, max = 10)
    private String contact;

    @NotNull(message = "Select event date")
    @FutureOrPresent
    private LocalDate date;

    @NotBlank(message = "Select event type")
    private String eventType;

    private String otherEventType;

    @NotBlank(message = "Select event day's")
    private String days;

    @NotBlank(message = "Lecation is required")
    @Size(min = 5, max = 100)
    private String location;

    private String additional;
}
