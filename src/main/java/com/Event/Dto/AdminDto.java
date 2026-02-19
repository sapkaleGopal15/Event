package com.Event.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AdminDto {

    @NotBlank(message = "Name is required")
    @Size(min = 5, max = 50)
    private String name;

    @NotBlank(message = "Email is required")
    @Email
    private String email;

    @NotBlank(message = "Mobile number is required")
    @Size(min = 10, max = 10)
    private String contact;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 15)
    private String password;

    @NotBlank(message = "Confirm password is required")
    private String confirmPassword;
}
