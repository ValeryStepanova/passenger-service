package com.efcon.passenger_service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreatePassengerRequest(@NotBlank
                                     @Pattern(regexp = "[A-Za-z]+\\s[A-Za-z]+",
                                             message = "Please enter both first and last name")
                                     String username,
                                     @NotBlank @Email @Pattern(regexp = "[a-zA-Z_0-9]+@gmail\\.com",
                                             message = "Please enter a valid gmail address")
                                     String email,
                                     @NotBlank
                                     @Pattern(regexp = "\\+375\\d{9}", message = "Please enter a valid Belarusian phone number in format +375XXXXXXXXX")
                                     String phone) {
}
